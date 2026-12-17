package ru.demo.jmp.zif.schema.type;

import java.util.Set;

import ru.demo.jmp.zif.schema.ui.navigator.NaviBranch;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeZifBranch extends JType {
  public final static TypeZifBranch INSTANCE = new TypeZifBranch();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public String getDescription() {
    return "Ветка";
  }

  @Override
  public JMenu getNavigator() {
    return NaviBranch.INSTANCE;
  }

}
