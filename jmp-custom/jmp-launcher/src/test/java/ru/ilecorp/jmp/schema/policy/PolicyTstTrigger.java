package ru.ilecorp.jmp.schema.policy;

import java.util.List;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.schema.type.TypeTstTrigger;

@JModelPart
public class PolicyTstTrigger extends JPolicy {
  public final static PolicyTstTrigger INSTANCE = new PolicyTstTrigger();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeTstTrigger.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        StateNew.INSTANCE,
        StatePublished.INSTANCE,
        StateArchive.INSTANCE);
  }

  @Override
  protected List<String> defineReleaseSequence() {
    return JPolicy.RELEASE_SEQ_123;
  }

  @Override
  protected Set<JFileType> defineFileTypes() {
    return Set.of(FileTypeGeneric.INSTANCE);
  }

  @JModelPart
  public static final class StateNew extends JPolicy.JState {
    public final static StateNew INSTANCE = new StateNew();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      if (changeSet.getNewState().equals(PolicyTstTrigger.StatePublished.INSTANCE)) {
        JDomainObject object = new JDomainObject(changeSet.getId());
        object.changes().setFullTitle(ctx.getLFName());
        object.applyChanges(ctx);
      }
    }
  }

  @JModelPart
  public static final class StatePublished extends JPolicy.JState {
    public final static StatePublished INSTANCE = new StatePublished();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }

    @Override
    public void promoteAction(JContext ctx, JSnapshotChanges changeSet) {
      JDomainObject object = new JDomainObject(changeSet.getId());
      object.changes().setFullTitle(ctx.getLogin());
      object.applyChanges(ctx);
    }
  }

  @JModelPart
  public static final class StateArchive extends JPolicy.JState {
    public final static StateArchive INSTANCE = new StateArchive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }
}
