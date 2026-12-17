package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuPromoteDemoteGeneric;

@JModelPart
public class MenuMySearchActions extends JMenu {
  public final static MenuMySearchActions INSTANCE = new MenuMySearchActions();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdTableRowsRemove.INSTANCE,
        MenuPromoteDemoteGeneric.INSTANCE);
  }
}
