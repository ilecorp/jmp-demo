package ru.demo.jmp.zif.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.type.TypeTire;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyTire extends JPolicy {
  public final static PolicyTire INSTANCE = new PolicyTire();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeTire.INSTANCE);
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
    return JPolicy.RELEASE_SEQ_0123;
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
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

  @JModelPart
  public static class StatePublished extends JState {
    public final static StatePublished INSTANCE = new StatePublished();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

  @JModelPart
  public static class StateConservation extends JState {
    public final static StateConservation INSTANCE = new StateConservation();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

  @JModelPart
  public static class StateDecommissioned extends JState {
    public final static StateDecommissioned INSTANCE = new StateDecommissioned();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

}
