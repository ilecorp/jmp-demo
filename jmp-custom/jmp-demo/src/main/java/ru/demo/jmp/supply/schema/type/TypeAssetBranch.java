package ru.demo.jmp.supply.schema.type;

import java.util.Set;

import ru.demo.jmp.supply.schema.ui.navigator.NaviAssetBranch;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;

@JModelPart
public class TypeAssetBranch extends JType {
  public final static TypeAssetBranch INSTANCE = new TypeAssetBranch();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public JMenu getNavigator() {
    return NaviAssetBranch.INSTANCE;
  }

}
