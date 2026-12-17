package ru.demo.jmp.td.schema.type;

import java.io.InputStream;
import java.util.List;
import java.util.Set;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;

import ru.demo.jmp.td.schema.attribute.AttrNumberOfSheets;
import ru.demo.jmp.td.schema.filetype.FileTypePDF;
import ru.demo.jmp.td.schema.policy.PolicyDocument;
import ru.demo.jmp.td.schema.relationship.RelDocument;
import ru.demo.jmp.td.schema.relationship.RelProjectSet;
import ru.demo.jmp.td.schema.relationship.RelSetOfDocumentsResponsible;
import ru.demo.jmp.td.schema.ui.navigator.NaviSetOfDocuments;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.domain.SelectObjectExpandDefault;
import ru.ilecorp.jmp.core.exception.JException;

@JModelPart
public class TypeSetOfDocuments extends JType {
  public final static TypeSetOfDocuments INSTANCE = new TypeSetOfDocuments();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrNumberOfSheets.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviSetOfDocuments.INSTANCE;
  }

  @Override
  protected Set<JRelationship> defineReplicateFromOnRelease() {
    return Set.of(RelProjectSet.INSTANCE);
  }

  @Override
  protected Set<JRelationship> defineReplicateToOnRelease() {
    return Set.of(RelSetOfDocumentsResponsible.INSTANCE);
  }

  @Override
  protected Set<JAttribute> defineResetOnRelease() {
    return Set.of(AttrNumberOfSheets.INSTANCE);
  }

  @Override
  public void releaseAction(JContext ctx, JSnapshotChanges changeSet) {
    List<SelectObjectExpandDefault.ExpandConnection> results = new JDomainObject(changeSet.getId()).expand(ctx,
        Set.of(RelDocument.INSTANCE),
        Set.of(TypeDocuments.INSTANCE),
        JDirection.TO, 1, SelectObjectExpandDefault.ExpandConnection.class,
        null, null,
        0);

    for (SelectObjectExpandDefault.ExpandConnection connection : results) {
      JDomainObject newDocument = new JDomainObject(connection.getRelated().getId()).release(ctx);
      new JDomainConnection().create(ctx, RelDocument.INSTANCE, new JDomainObject(changeSet.getNewId()),
          newDocument);
    }
  }

  @Override
  public void createAction(JContext ctx, JSnapshotChanges changeSet) {
    JDomainObject setDO = new JDomainObject(changeSet.getId());
    SelectObjectBasics basics = setDO.selectBasics(ctx);

    JDomainObject draw = new JDomainObject();
    draw.changes().setCode(basics.getCode() + "-DR");
    draw.create(ctx, TypeDraw.INSTANCE, PolicyDocument.INSTANCE);
    JDomainConnection connection1 = new JDomainConnection();
    connection1.create(ctx, RelDocument.INSTANCE, setDO, draw);

    JDomainObject estimate = new JDomainObject();
    estimate.changes().setCode(basics.getCode() + "-SM");
    estimate.create(ctx, TypeEstimate.INSTANCE, PolicyDocument.INSTANCE);
    JDomainConnection connection2 = new JDomainConnection();
    connection2.create(ctx, RelDocument.INSTANCE, setDO, estimate);

    JDomainObject spec = new JDomainObject();
    spec.changes().setCode(basics.getCode() + "-SP");
    spec.create(ctx, TypeSpec.INSTANCE, PolicyDocument.INSTANCE);
    JDomainConnection connection3 = new JDomainConnection();
    connection3.create(ctx, RelDocument.INSTANCE, setDO, spec);
  }

  @Override
  public void deleteCheck(JContext ctx, JSnapshotChanges changeSet) {
    // удаляем вложенные документы
    List<SelectObjectExpandDefault.ExpandConnection> results = new JDomainObject(changeSet.getId()).expand(ctx,
        Set.of(RelDocument.INSTANCE),
        Set.of(TypeDocuments.INSTANCE),
        JDirection.TO, 1, SelectObjectExpandDefault.ExpandConnection.class,
        null, null,
        0);

    for (SelectObjectExpandDefault.ExpandConnection connection : results) {
      new JDomainObject(connection.getRelated().getId()).delete(ctx);
    }
  }

  @Override
  public void checkinAction(JContext ctx, JSnapshotChanges changeSet) {
    if (changeSet.getPostCheckin().fileType() != FileTypePDF.INSTANCE)
      return;

    try {
      JDomainObject object = new JDomainObject(changeSet.getId());
      InputStream is = object.checkout(ctx, changeSet.getPostCheckin().fid());
      PDDocument document = Loader.loadPDF(new RandomAccessReadBuffer(is));
      object.changes().setAttributeValue(AttrNumberOfSheets.INSTANCE, document.getNumberOfPages());
      object.applyChanges(ctx);

      document.close();
    } catch (Exception ex) {
      throw new JException(ex);
    }
  }
}
