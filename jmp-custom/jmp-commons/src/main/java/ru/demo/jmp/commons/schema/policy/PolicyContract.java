package ru.demo.jmp.commons.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypeContract;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyContract extends JPolicy {
  public final static PolicyContract INSTANCE = new PolicyContract();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeContract.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        StateNew.INSTANCE,
        StateApproval.INSTANCE,
        StateSigning.INSTANCE,
        StateExecution.INSTANCE,
        StateCompleted.INSTANCE);
  }

  @Override
  protected List<String> defineReleaseSequence() {
    return JPolicy.RELEASE_SEQ_EMPTY;
  }

  @Override
  protected Set<JFileType> defineFileTypes() {
    return Set.of();
  }

  @JModelPart
  public static class StateNew extends JState {
    public final static StateNew INSTANCE = new StateNew();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateApproval extends JState {
    public final static StateApproval INSTANCE = new StateApproval();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateSigning extends JState {
    public final static StateSigning INSTANCE = new StateSigning();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateExecution extends JState {
    public final static StateExecution INSTANCE = new StateExecution();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateCompleted extends JState {
    public final static StateCompleted INSTANCE = new StateCompleted();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }
}
