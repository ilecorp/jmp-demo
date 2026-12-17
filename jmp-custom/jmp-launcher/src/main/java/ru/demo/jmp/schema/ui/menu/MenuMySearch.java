package ru.demo.jmp.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdMyObjectNavigator;
import ru.demo.jmp.commons.schema.ui.command.CmdMySearchAction;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuMySearch extends JMenu {
  public final static MenuMySearch INSTANCE = new MenuMySearch();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(CmdMyObjectNavigator.INSTANCE, CmdMySearchAction.INSTANCE);
  }
}
