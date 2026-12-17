package ru.demo.jmp.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdAppAbout;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.support.schema.command.CmdAppSupportCreate;
import ru.ilecorp.jmp.support.schema.command.CmdAppSupportInspectorDesk;
import ru.ilecorp.jmp.support.schema.command.CmdAppSupportMyDesk;

@JModelPart
public class MenuMyHelpActions extends JMenu {
  public final static MenuMyHelpActions INSTANCE = new MenuMyHelpActions();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdAppAbout.INSTANCE,
        CmdAppSupportInspectorDesk.INSTANCE,
        CmdAppSupportMyDesk.INSTANCE,
        CmdAppSupportCreate.INSTANCE);
  }

  @Override
  public String resolveIcon(JContext ctx, JRequestParams requestParams) {
    return "../images/jmpHelp.svg";
  }
}
