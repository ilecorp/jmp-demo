package ru.demo.jmp.zif.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.role.RoleVehicleInspector;
import ru.demo.jmp.zif.schema.role.RoleVehicleManager;
import ru.demo.jmp.zif.schema.type.TypeVehicle;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;

@JModelPart
public class PolicyVehicle extends JPolicy {
  public final static PolicyVehicle INSTANCE = new PolicyVehicle();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeVehicle.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        StateNew.INSTANCE,
        StatePublished.INSTANCE,
        StateConservation.INSTANCE,
        StateDecommissioned.INSTANCE);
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
  public static class StateNew extends JState {
    public final static StateNew INSTANCE = new StateNew();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByRole(RoleVehicleInspector.INSTANCE, JACS.ALL),
          new JAccessByRole(RoleVehicleManager.INSTANCE, JACS.READ, JACS.MODIFY, JACS.CHECKOUT,
              JACS.CHECKIN,
              JACS.CREATE,
              JACS.DELETE,
              JACS.PROMOTE));
    }
  }

  @JModelPart
  public static class StatePublished extends JState {
    public final static StatePublished INSTANCE = new StatePublished();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByRole(RoleVehicleInspector.INSTANCE, JACS.ALL),
          new JAccessByRole(RoleVehicleManager.INSTANCE, JACS.READ, JACS.MODIFY, JACS.CHECKOUT,
              JACS.CHECKIN,
              JACS.PROMOTE));
    }

    @Override
    protected Set<JState> defineExternalStates() {
      return Set.of(StateRepair.INSTANCE, StateIdle.INSTANCE);
    }
  }

  // Внешний статус: Ремонт

  @JModelPart
  public static class StateRepair extends JState {
    public final static StateRepair INSTANCE = new StateRepair();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of();
    }
  }

  // Внешний статус: Простой

  @JModelPart
  public static class StateIdle extends JState {
    public final static StateIdle INSTANCE = new StateIdle();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of();
    }
  }

  @JModelPart
  public static class StateConservation extends JState {
    public final static StateConservation INSTANCE = new StateConservation();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByRole(RoleVehicleInspector.INSTANCE, JACS.ALL),
          new JAccessByRole(RoleVehicleManager.INSTANCE, JACS.READ, JACS.CHECKOUT, JACS.PROMOTE));
    }
  }

  @JModelPart
  public static class StateDecommissioned extends JState {
    public final static StateDecommissioned INSTANCE = new StateDecommissioned();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByRole(RoleVehicleInspector.INSTANCE, JACS.ALL),
          new JAccessByRole(RoleVehicleManager.INSTANCE, JACS.CHECKOUT, JACS.READ));
    }
  }

}
