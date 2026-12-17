package ru.demo.jmp.commons.schema.role;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JRole;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class RolePersonAdmin extends JRole {
  public final static RolePersonAdmin INSTANCE = new RolePersonAdmin();

  @Override
  protected Set<JRole> defineParents() {
    return Set.of(RolePersonView.INSTANCE);
  }
}
