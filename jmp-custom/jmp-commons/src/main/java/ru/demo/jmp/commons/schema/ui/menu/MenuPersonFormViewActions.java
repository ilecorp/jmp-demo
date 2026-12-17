package ru.demo.jmp.commons.schema.ui.menu;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;

@JModelPart
public class MenuPersonFormViewActions extends JMenu {
  public final static MenuPersonFormViewActions INSTANCE = new MenuPersonFormViewActions();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Form Edit Demo";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdObjectFormEnableEdit.INSTANCE);
  }
}
