package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdRouteTaskDesk;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuApprovalDesk extends JMenu {
  public final static MenuApprovalDesk INSTANCE = new MenuApprovalDesk();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdRouteTaskDesk.INSTANCE);
  }

  @Override
  public boolean resolveShow(JContext ctx, JRequestParams requestParams) {
    return false;
  }
}
