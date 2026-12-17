package ru.demo.jmp.zif.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.zif.schema.ui.command.CmdZifModelsDesk;
import ru.demo.jmp.zif.schema.ui.command.CmdZifReferencesDesk;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuZifDemoDesk extends JMenu {
  public final static MenuZifDemoDesk INSTANCE = new MenuZifDemoDesk();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdZifModelsDesk.INSTANCE,
        CmdZifReferencesDesk.INSTANCE);
  }

  @Override
  public boolean resolveShow(JContext ctx, JRequestParams requestParams) {
    return ctx.isSystemAdmin();
  }
}
