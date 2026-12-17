package ru.demo.jmp.commons.schema.ui.navigator;

import java.util.List;

import ru.demo.jmp.commons.schema.tree.TreeBusinessUnits;
import ru.demo.jmp.commons.schema.ui.command.CmdBusinessUnitChilds;
import ru.demo.jmp.commons.schema.ui.command.CmdCompanyMembers;
import ru.demo.jmp.commons.schema.ui.form.FormCompanyView;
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
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateRefreshOpenerAndFancyTree;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;

@JModelPart
public class NaviCompany extends JMenu {
  public final static NaviCompany INSTANCE = new NaviCompany();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Categories";
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(
        JRequestParams.DEFAULT_CATEGORY, CmdPropertiesCategory.INSTANCE,
        JSettings.EXPAND_CHILDS, TreeBusinessUnits.INSTANCE);
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdPropertiesCategory.INSTANCE,
        CmdCompanyMembers.INSTANCE,
        CmdBusinessUnitChilds.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @JModelPart
  public static class CmdPropertiesCategory extends JCommand {
    public final static CmdPropertiesCategory INSTANCE = new CmdPropertiesCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(FormCompanyView.INSTANCE, JTarget.CONTENT, null,
          MenuActions.INSTANCE, null);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.properties");
    }
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdObjectFormEnableEdit.INSTANCE);
    }
  }

  @JModelPart
  public static class MenuUnitCreateActions extends JMenu {
    public final static MenuUnitCreateActions INSTANCE = new MenuUnitCreateActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateRefreshOpenerAndFancyTree.INSTANCE);
    }
  }
}
