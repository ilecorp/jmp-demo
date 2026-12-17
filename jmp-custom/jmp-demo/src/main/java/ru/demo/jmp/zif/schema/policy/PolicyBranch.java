package ru.demo.jmp.zif.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.type.TypeZifBranch;
import ru.demo.jmp.zif.schema.type.TypeZifModel;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class PolicyBranch extends JPolicy {
  public final static PolicyBranch INSTANCE = new PolicyBranch();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeZifModel.INSTANCE, TypeZifBranch.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        StateNew.INSTANCE);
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
      return Set.of(new JAccessByPublic(JACS.ALL));
    }
  }

}
