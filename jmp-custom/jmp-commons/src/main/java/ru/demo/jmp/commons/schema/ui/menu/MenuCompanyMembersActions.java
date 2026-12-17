package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdCompanyMemberAdd;
import ru.demo.jmp.commons.schema.ui.command.CmdCompanyMemberExclude;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuCompanyMembersActions extends JMenu {
  public final static MenuCompanyMembersActions INSTANCE = new MenuCompanyMembersActions();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdCompanyMemberAdd.INSTANCE,
        CmdCompanyMemberExclude.INSTANCE);
  }
}
