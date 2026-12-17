package ru.demo.jmp.td.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.td.schema.filetype.FileTypePDF;
import ru.demo.jmp.td.schema.type.TypeDocuments;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.exception.JException;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;

@JModelPart
public class PolicyDocument extends JPolicy {
  public final static PolicyDocument INSTANCE = new PolicyDocument();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeDocuments.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE, StatePublish.INSTANCE, StateApproval.INSTANCE, StateApproved.INSTANCE,
        StateArchive.INSTANCE);
  }

  @Override
  protected List<String> defineReleaseSequence() {
    return JPolicy.RELEASE_SEQ_0123;
  }

  @Override
  protected Set<JFileType> defineFileTypes() {
    return Set.of(FileTypeGeneric.INSTANCE, FileTypePDF.INSTANCE);
  }

  @JModelPart
  public static final class StateNew extends JPolicy.JState {
    public final static StateNew INSTANCE = new StateNew();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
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
    public void promoteCheck(JContext ctx, JSnapshotChanges changeSet) {
      JDomainObject object = new JDomainObject(changeSet.getId());
      SelectObjectBasics basics = object.selectBasics(ctx);

      if (object.selectFiles(ctx, FileTypePDF.INSTANCE).isEmpty())
        throw new JException(
            "Перед отправкой на согласование необходимо загрузить итоговый pdf файл в документ " + basics.getCode());
    }

  }

  @JModelPart
  public static final class StateApproval extends JPolicy.JState {
    public final static StateApproval INSTANCE = new StateApproval();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

  @JModelPart
  public static final class StateApproved extends JPolicy.JState {
    public final static StateApproved INSTANCE = new StateApproved();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

  @JModelPart
  public static final class StateArchive extends JPolicy.JState {
    public final static StateArchive INSTANCE = new StateArchive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }
}
