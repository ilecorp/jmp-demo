package ru.demo.jmp.td.schema.type;

import java.io.InputStream;
import java.util.Set;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;

import ru.demo.jmp.td.schema.attribute.AttrNumberOfSheets;
import ru.demo.jmp.td.schema.filetype.FileTypePDF;
import ru.demo.jmp.td.schema.ui.navigator.NaviDocument;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.exception.JException;

@JModelPart
public class TypeDocuments extends JType {
  public final static TypeDocuments INSTANCE = new TypeDocuments();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrNumberOfSheets.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviDocument.INSTANCE;
  }

  @Override
  protected Set<JAttribute> defineResetOnRelease() {
    return Set.of(AttrNumberOfSheets.INSTANCE);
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
