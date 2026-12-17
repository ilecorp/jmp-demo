package ru.demo.jmp.supply.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.supply.schema.type.TypeAssetBranch;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyAssetBranch extends JPolicy {
  public final static PolicyAssetBranch INSTANCE = new PolicyAssetBranch();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeAssetBranch.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(StateNew.INSTANCE, StatePublish.INSTANCE);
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
}
