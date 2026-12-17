package ru.ilecorp.jmp.schema.policy;

import java.util.List;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.schema.type.TypeTypeA;

@JModelPart
public class PolicyTstPolicyA2 extends JPolicy {
  public final static PolicyTstPolicyA2 INSTANCE = new PolicyTstPolicyA2();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeTypeA.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE);
  }

  @Override
  protected List<String> defineReleaseSequence() {
    return JPolicy.RELEASE_SEQ_123;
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
}
