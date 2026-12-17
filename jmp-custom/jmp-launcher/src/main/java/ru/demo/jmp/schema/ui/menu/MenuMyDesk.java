package ru.demo.jmp.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.menu.MenuApprovalDesk;
import ru.demo.jmp.commons.schema.ui.menu.MenuProjectManagementDesk;
import ru.demo.jmp.commons.schema.ui.menu.MenuTestDesk;
import ru.demo.jmp.supply.schema.ui.menu.MenuAssetEquipmentDesk;
import ru.demo.jmp.td.schema.ui.menu.MenuDocumentsFlowDesk;
import ru.demo.jmp.zif.schema.ui.menu.MenuZifDemoDesk;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuMyDesk extends JMenu {
  public final static MenuMyDesk INSTANCE = new MenuMyDesk();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "MyDesk";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        MenuProjectManagementDesk.INSTANCE,
        MenuApprovalDesk.INSTANCE,
        MenuTestDesk.INSTANCE,
        MenuDocumentsFlowDesk.INSTANCE,
        MenuZifDemoDesk.INSTANCE,
        MenuAssetEquipmentDesk.INSTANCE,
        JModel.getMenuOrUndefined("MenuTstUiDesk"));
  }
}
