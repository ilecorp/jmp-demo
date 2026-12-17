package ru.demo.jmp.td.schema.policy;

import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.multipdf.PDFMergerUtility;

import ru.demo.jmp.td.schema.filetype.FileTypePDF;
import ru.demo.jmp.td.schema.filetype.FileTypePDFArchive;
import ru.demo.jmp.td.schema.relationship.RelDocument;
import ru.demo.jmp.td.schema.select.SelectSetChildDocumentsExpand;
import ru.demo.jmp.td.schema.type.TypeDocuments;
import ru.demo.jmp.td.schema.type.TypeSetOfDocuments;
import ru.demo.jmp.td.schema.ui.navigator.NaviSetOfDocuments;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.exception.JException;

@JModelPart
public class PolicySetOfDocuments extends JPolicy {
  public final static PolicySetOfDocuments INSTANCE = new PolicySetOfDocuments();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeSetOfDocuments.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE, StatePublish.INSTANCE,
        StateApproval.INSTANCE, StateApproved.INSTANCE,
        StateArchive.INSTANCE);
  }

  @Override
  protected List<String> defineReleaseSequence() {
    return JPolicy.RELEASE_SEQ_0123;
  }

  @Override
  protected Set<JFileType> defineFileTypes() {
    return Set.of(FileTypePDF.INSTANCE, FileTypePDFArchive.INSTANCE);
  }

  @JModelPart
  public static final class StateNew extends JPolicy.JState {
    public final static StateNew INSTANCE = new StateNew();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), true);
    }

    @Override
    public void demoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), false);
    }
  }

  @JModelPart
  public static final class StatePublish extends JPolicy.JState {
    public final static StatePublish INSTANCE = new StatePublish();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), true);
    }

    @Override
    public void demoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), false);
    }
  }

  @JModelPart
  public static final class StateApproval extends JPolicy.JState {
    public final static StateApproval INSTANCE = new StateApproval();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), true);
      mergePdf(ctx, changeSet.getId());
    }

    @Override
    public void demoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), false);
    }

  }

  @JModelPart
  public static final class StateApproved extends JPolicy.JState {
    public final static StateApproved INSTANCE = new StateApproved();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), true);
    }

    @Override
    public void demoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), false);
    }

    @Override
    public void promoteCheck(JContext ctx, JSnapshotChanges changeSet) {
      JDomainObject object = new JDomainObject(changeSet.getId());

      if (object.selectFiles(ctx, FileTypePDFArchive.INSTANCE).isEmpty())
        throw new JException(
            "Перед отправкой комплекта в архив, необходимо загрузить архивный pdf экземпляр");
    }
  }

  @JModelPart
  public static final class StateArchive extends JPolicy.JState {
    public final static StateArchive INSTANCE = new StateArchive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), true);
    }

    @Override
    public void demoteAction(JContext ctx, JSnapshotChanges changeSet) {
      promoteDemoteChilds(ctx, changeSet.getId(), false);
    }
  }

  private static void promoteDemoteChilds(JContext ctx, UUID oid, boolean promote) {
    // синхронно меняем статус вложенных документов
    List<SelectSetChildDocumentsExpand.ExpandConnection> results = new JDomainObject(oid).expand(ctx,
        Set.of(RelDocument.INSTANCE),
        Set.of(TypeDocuments.INSTANCE),
        JDirection.TO, 1, SelectSetChildDocumentsExpand.ExpandConnection.class,
        null, null,
        0);

    for (SelectSetChildDocumentsExpand.ExpandConnection connection : results) {
      if (promote) {
        new JDomainObject(connection.getRelated().getId()).promote(ctx);
      } else {
        new JDomainObject(connection.getRelated().getId()).demote(ctx);
      }
    }
  }

  private static void mergePdf(JContext ctx, UUID oid) {
    try (PipedInputStream pipedInputStream = new PipedInputStream();
        PipedOutputStream pipedOutputStream = new PipedOutputStream(pipedInputStream)) {

      PDFMergerUtility pdfMerger = new PDFMergerUtility();

      JDomainObject setOfDocumentsDO = new JDomainObject(oid);
      SelectObjectBasics basics = setOfDocumentsDO.selectBasics(ctx);

      List<SelectSetChildDocumentsExpand.ExpandConnection> results = (List<SelectSetChildDocumentsExpand.ExpandConnection>) NaviSetOfDocuments.InquiryChildDocuments.INSTANCE
          .resolveQueryResult(ctx, JRequestParams.of(JRequestParams.OID, oid.toString()), new JRequestBody())
          .getResults();

      List<InputStream> documentStreams = new ArrayList<>();

      try {
        for (SelectSetChildDocumentsExpand.ExpandConnection connection : results) {
          JDomainObject document = new JDomainObject(connection.getRelated().getId());
          UUID fid = document.selectFiles(ctx, FileTypePDF.INSTANCE).get(0).id();
          InputStream documentStream = document.checkout(ctx, fid);
          documentStreams.add(documentStream);
          pdfMerger.addSource(new RandomAccessReadBuffer(documentStream));
        }

        pdfMerger.setDestinationStream(pipedOutputStream);

        CompletableFuture<Void> mergeFuture = CompletableFuture.runAsync(() -> {
          try {
            pdfMerger.mergeDocuments(null);
            pipedOutputStream.close();
          } catch (IOException | IllegalStateException e) {
            throw new RuntimeException("PDF merge failed", e);
          }
        });

        setOfDocumentsDO.checkin(ctx, pipedInputStream, FileTypePDF.INSTANCE, basics.getCode() + ".pdf");

        mergeFuture.get();
      } finally {
        for (InputStream stream : documentStreams) {
          try {
            stream.close();
          } catch (IOException e) {
            System.out.println(e);
          }
        }
      }

    } catch (Exception ex) {
      throw new JException(ex);
    }
  }
}
