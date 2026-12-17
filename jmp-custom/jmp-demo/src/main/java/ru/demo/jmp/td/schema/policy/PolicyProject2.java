package ru.demo.jmp.td.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.td.schema.type.TypeDocProject;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyProject2 extends JPolicy {
  public final static PolicyProject2 INSTANCE = new PolicyProject2();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeDocProject.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE, StatePublish.INSTANCE, StateDone.INSTANCE);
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
  }

  @JModelPart
  public static final class StateDone extends JPolicy.JState {
    public final static StateDone INSTANCE = new StateDone();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }
}
