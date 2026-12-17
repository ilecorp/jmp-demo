package ru.ilecorp.jmp.schema.policy;

import java.util.List;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.schema.role.RoleAccess1;
import ru.ilecorp.jmp.schema.role.RoleAccess2;
import ru.ilecorp.jmp.schema.role.RoleAccess3;
import ru.ilecorp.jmp.schema.type.TypeTstAccess;

@JModelPart
public class PolicyTstAccess extends JPolicy {
  public final static PolicyTstAccess INSTANCE = new PolicyTstAccess();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeTstAccess.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        State1.INSTANCE,
        State2.INSTANCE,
        State3.INSTANCE);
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
  public static final class State1 extends JPolicy.JState {
    public final static State1 INSTANCE = new State1();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByRole(RoleAccess1.INSTANCE, JACS.CREATE),
          new JAccessByOwner(JACS.READ, JACS.SHOW, JACS.MODIFY, JACS.DELETE,
              JACS.PROMOTE));
    }
  }

  @JModelPart
  public static final class State2 extends JPolicy.JState {
    public final static State2 INSTANCE = new State2();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByOwner(JACS.READ, JACS.SHOW, JACS.MODIFY, JACS.DELETE),
          new JAccessByRole(RoleAccess1.INSTANCE, JACS.READ, JACS.SHOW, JACS.MODIFY,
              JACS.DELETE));
    }
  }

  @JModelPart
  public static final class State3 extends JPolicy.JState {
    public final static State3 INSTANCE = new State3();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(
          new JAccessByRole(RoleAccess2.INSTANCE, JACS.READ, JACS.SHOW, JACS.CHECKOUT),
          new JAccessByRole(RoleAccess3.INSTANCE, JACS.READ, JACS.CHECKOUT));
    }
  }

}
