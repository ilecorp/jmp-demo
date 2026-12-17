package ru.demo.jmp.commons.schema.type;

import java.util.Set;

import ru.demo.jmp.commons.schema.attribute.AttrSAPID;
import ru.demo.jmp.commons.schema.ui.navigator.NaviProject;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeProject extends JType {
  public final static TypeProject INSTANCE = new TypeProject();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of(AttrSAPID.INSTANCE);
  }

  @Override
  public JMenu getNavigator() {
    return NaviProject.INSTANCE;
  }
}
