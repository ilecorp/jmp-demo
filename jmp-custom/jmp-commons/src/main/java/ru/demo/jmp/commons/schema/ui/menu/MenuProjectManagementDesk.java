package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdCompanyDesk;
import ru.demo.jmp.commons.schema.ui.command.CmdPersonDesk;
import ru.demo.jmp.commons.schema.ui.command.CmdProjectDesk;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuProjectManagementDesk extends JMenu {
  public final static MenuProjectManagementDesk INSTANCE = new MenuProjectManagementDesk();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdCompanyDesk.INSTANCE,
        CmdPersonDesk.INSTANCE,
        CmdProjectDesk.INSTANCE);
  }
}
