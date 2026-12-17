package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdFormDemo;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuTestDesk extends JMenu {
  public final static MenuTestDesk INSTANCE = new MenuTestDesk();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdFormDemo.INSTANCE);
  }

  @Override
  public boolean resolveShow(JContext ctx, JRequestParams requestParams) {
    return ctx.isSystemAdmin();
  }
}
