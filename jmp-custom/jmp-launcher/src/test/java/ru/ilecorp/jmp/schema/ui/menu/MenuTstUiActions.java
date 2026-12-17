package ru.ilecorp.jmp.schema.ui.menu;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public final class MenuTstUiActions extends JMenu {
  public final static MenuTstUiActions INSTANCE = new MenuTstUiActions();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "UI Test";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        MenuTstUiDesk.CmdForm.INSTANCE,
        MenuTstUiDesk.CmdFormRight.INSTANCE,
        MenuTstUiDesk.CmdTable.INSTANCE,
        MenuTstUiDesk.CmdPortal.INSTANCE,
        MenuTstUiDesk.CmdNavigator.INSTANCE);
  }
}
