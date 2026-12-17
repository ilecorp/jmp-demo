package ru.demo.jmp.supply.schema.ui.navigator;

import java.util.List;

import ru.demo.jmp.supply.schema.ui.form.FormAssetNodeView;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFilesCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;

@JModelPart
public class NaviAssetPart extends JMenu {

  public final static NaviAssetPart INSTANCE = new NaviAssetPart();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        NaviAssetPart.CmdProperties.INSTANCE,
        CmdObjectFilesCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(JSettings.DEFAULT_CATEGORY, CmdObjectFilesCategory.INSTANCE);
  }

  @JModelPart
  public static class CmdProperties extends JCommand {
    public final static CmdProperties INSTANCE = new CmdProperties();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(FormAssetNodeView.INSTANCE, JTarget.CONTENT, null,
          Actions.INSTANCE, null);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.properties");
    }

    @JModelPart
    public static class Actions extends JMenu {
      public final static Actions INSTANCE = new Actions();

      @Override
      public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
        return List.of(CmdObjectFormEnableEdit.INSTANCE);
      }
    }
  }
}
