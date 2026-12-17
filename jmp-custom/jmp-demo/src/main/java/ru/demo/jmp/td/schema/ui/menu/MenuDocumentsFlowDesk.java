package ru.demo.jmp.td.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.td.schema.ui.command.CmdProjectsDesk;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuDocumentsFlowDesk extends JMenu {
  public final static MenuDocumentsFlowDesk INSTANCE = new MenuDocumentsFlowDesk();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdProjectsDesk.INSTANCE);
  }

  @Override
  public boolean resolveShow(JContext ctx, JRequestParams requestParams) {
    return ctx.isSystemAdmin();
  }
}
