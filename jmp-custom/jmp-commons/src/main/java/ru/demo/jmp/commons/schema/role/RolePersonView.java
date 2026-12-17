package ru.demo.jmp.commons.schema.role;

import ru.ilecorp.jmp.core.admin.JRole;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class RolePersonView extends JRole {
  public final static RolePersonView INSTANCE = new RolePersonView();

}
