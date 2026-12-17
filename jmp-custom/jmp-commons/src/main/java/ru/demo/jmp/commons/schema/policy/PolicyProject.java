package ru.demo.jmp.commons.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypeProject;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyProject extends JPolicy {
  public final static PolicyProject INSTANCE = new PolicyProject();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeProject.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE, StateApproval.INSTANCE, StateImplementation.INSTANCE, StateArchive.INSTANCE);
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

    @Override
    protected Set<JState> defineExternalStates() {
      return Set.of(
          StateExternalAccounting.INSTANCE,
          StateExternalFinance.INSTANCE,
          StateExternalDirector.INSTANCE);
    }
  }

  @JModelPart
  public static class StateImplementation extends JState {
    public final static StateImplementation INSTANCE = new StateImplementation();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateArchive extends JState {
    public final static StateArchive INSTANCE = new StateArchive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of();
    }
  }

  @JModelPart
  public static class StateExternalAccounting extends JState {
    public final static StateExternalAccounting INSTANCE = new StateExternalAccounting();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateExternalFinance extends JState {
    public final static StateExternalFinance INSTANCE = new StateExternalFinance();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static class StateExternalDirector extends JState {
    public final static StateExternalDirector INSTANCE = new StateExternalDirector();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }
}
