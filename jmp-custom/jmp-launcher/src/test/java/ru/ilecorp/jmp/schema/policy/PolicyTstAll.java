package ru.ilecorp.jmp.schema.policy;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JFileType;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;
import ru.ilecorp.jmp.schema.type.TypeTstFull;
import ru.ilecorp.jmp.schema.type.TypeTstRefList;
import ru.ilecorp.jmp.schema.type.TypeTstUnique;

@JModelPart
public class PolicyTstAll extends JPolicy {
  public final static PolicyTstAll INSTANCE = new PolicyTstAll();

  @Override
  protected Set<JType> defineTypes() {
    return Set.of(TypeTstFull.INSTANCE, TypeTstAllNew.INSTANCE, TypeTstRefList.INSTANCE, TypeTstUnique.INSTANCE,
        TypePerson.INSTANCE);
  }

  @Override
  protected List<JState> defineStates() {
    return List.of(
        StateNew.INSTANCE,
        StatePublished.INSTANCE,
        StateArchive.INSTANCE);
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
  public static final class StateNew extends JPolicy.JState {
    public final static StateNew INSTANCE = new StateNew();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static final class StatePublished extends JPolicy.JState {
    public final static StatePublished INSTANCE = new StatePublished();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }

  @JModelPart
  public static final class StateArchive extends JPolicy.JState {
    public final static StateArchive INSTANCE = new StateArchive();

    @Override
    protected Set<JRoleAccess> defineAccess() {
      return JPolicy.PUBLIC_READ_ACCESS;
    }
  }
}
