package ru.demo.jmp.td.schema.policy;

import java.util.List;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.core.schema.role.RoleSystemAdmin;

@JModelPart
public class PolicyRouteResult extends JPolicy {
  public final static PolicyRouteResult INSTANCE = new PolicyRouteResult();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of();
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateApproved.INSTANCE, StateRejected.INSTANCE);
  }

  @Override
  protected List<String> defineReleaseSequence() {
    return JPolicy.RELEASE_SEQ_EMPTY;
  }

  @Override
  protected Set<JFileType> defineFileTypes() {
    return Set.of(FileTypeGeneric.INSTANCE);
  }

  @JModelPart
  public static class StateApproved extends JState {
    public final static StateApproved INSTANCE = new StateApproved();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByRole(RoleSystemAdmin.INSTANCE, JACS.READ, JACS.CHECKOUT, JACS.PROMOTE));
    }
  }

  @JModelPart
  public static class StateRejected extends JState {
    public final static StateRejected INSTANCE = new StateRejected();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.READ, JACS.CHECKOUT),
          new JAccessByOwner(JACS.READ, JACS.RELEASE, JACS.DEMOTE, JACS.CHECKOUT));
    }
  }
}
