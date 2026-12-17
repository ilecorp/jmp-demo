package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdBusinessUnitChildCreate;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemoveAndRefreshFancyTree;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuPromoteDemoteGeneric;

@JModelPart
public class MenuBusinessUnitChildsActions extends JMenu {
  public final static MenuBusinessUnitChildsActions INSTANCE = new MenuBusinessUnitChildsActions();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdBusinessUnitChildCreate.INSTANCE,
        CmdTableRowsRemoveAndRefreshFancyTree.INSTANCE,
        MenuPromoteDemoteGeneric.INSTANCE);
  }
}