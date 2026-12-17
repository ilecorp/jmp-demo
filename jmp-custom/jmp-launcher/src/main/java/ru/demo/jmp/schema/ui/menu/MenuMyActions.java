package ru.demo.jmp.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.menu.MenuMyPersonActions;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuMyActions extends JMenu {
  public final static MenuMyActions INSTANCE = new MenuMyActions();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "MyActions";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        MenuMyPersonActions.INSTANCE,
        MenuMyHelpActions.INSTANCE,
        JModel.getMenuOrUndefined("MenuTstUiActions"));
  }
}
