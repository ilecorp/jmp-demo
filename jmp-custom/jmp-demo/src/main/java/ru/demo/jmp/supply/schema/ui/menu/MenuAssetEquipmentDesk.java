package ru.demo.jmp.supply.schema.ui.menu;

import java.util.List;

import ru.demo.jmp.supply.schema.ui.command.CmdAssetRootsDesk;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class MenuAssetEquipmentDesk extends JMenu {
  public final static MenuAssetEquipmentDesk INSTANCE = new MenuAssetEquipmentDesk();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdAssetRootsDesk.INSTANCE);
  }

  @Override
  public boolean resolveShow(JContext ctx, JRequestParams requestParams) {
    return ctx.isSystemAdmin();
  }
}
