package ru.demo.jmp.td.schema.type;

import java.util.Set;

import ru.demo.jmp.td.schema.attribute.AttrProjectPlanEnd;
import ru.demo.jmp.td.schema.ui.navigator.NaviDocProject;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeDocProject extends JType {
  public final static TypeDocProject INSTANCE = new TypeDocProject();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrProjectPlanEnd.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviDocProject.INSTANCE;
  }
}
