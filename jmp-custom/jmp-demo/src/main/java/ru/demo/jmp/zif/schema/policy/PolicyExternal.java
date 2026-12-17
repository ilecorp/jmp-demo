package ru.demo.jmp.zif.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.type.TypeTire;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyExternal extends JPolicy {
  public final static PolicyExternal INSTANCE = new PolicyExternal();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeTire.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        StateRepair.INSTANCE);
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
  public static class StateRepair extends JState {
    public final static StateRepair INSTANCE = new StateRepair();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

}
