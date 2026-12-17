package ru.demo.jmp.commons.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.role.RolePersonAdmin;
import ru.demo.jmp.commons.schema.role.RolePersonView;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;

@JModelPart
public class PolicyPerson extends JPolicy {
  public final static PolicyPerson INSTANCE = new PolicyPerson();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypePerson.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE, StateActive.INSTANCE, StateArchive.INSTANCE);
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
          new JAccessByRole(RolePersonAdmin.INSTANCE, JACS.CREATE),
          new JAccessByPublic(JACS.READ, JACS.CHECKOUT),
          new JAccessByOwner(JACS.READ, JACS.CHECKOUT),
          new JAccessByOwner(JACS.PROMOTE));
    }
  }

  @JModelPart
  public static class StateActive extends JState {
    public final static StateActive INSTANCE = new StateActive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByRole(RolePersonView.INSTANCE, JACS.READ, JACS.SHOW, JACS.CHECKOUT));
    }

  }

  @JModelPart
  public static class StateArchive extends JState {
    public final static StateArchive INSTANCE = new StateArchive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByOrgAndPrj(RolePersonView.INSTANCE, JACS.READ));
    }
  }
}
