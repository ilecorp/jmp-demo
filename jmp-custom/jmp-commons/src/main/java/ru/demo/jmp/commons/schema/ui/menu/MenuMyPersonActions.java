package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdAppLogout;
import ru.demo.jmp.commons.schema.ui.command.CmdMyProfile;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdKeycloakAdmin;

@JModelPart
public class MenuMyPersonActions extends JMenu {
  public final static MenuMyPersonActions INSTANCE = new MenuMyPersonActions();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getLFName();
  }

  @Override
  public String resolveIcon(JContext ctx, JRequestParams requestParams) {
    return "../images/jmpPerson.svg";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdKeycloakAdmin.INSTANCE,
        CmdMyProfile.INSTANCE,
        CmdAppLogout.INSTANCE);
  }
}
