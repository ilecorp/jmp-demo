package ru.ilecorp.jmp.schema.ui.navigator;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;
import ru.ilecorp.jmp.schema.ui.form.FormTstUi;
import ru.ilecorp.jmp.schema.ui.menu.MenuTstUiDesk;
import ru.ilecorp.jmp.schema.ui.portal.PortalTstUi;
import ru.ilecorp.jmp.schema.ui.tree.TreeTstUi;

@JModelPart
public final class NaviTstUi extends JMenu {
  public final static NaviTstUi INSTANCE = new NaviTstUi();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "UI Test Categories";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdProperties.INSTANCE,
        MenuTstUiDesk.CmdTable.INSTANCE,
        CmdPortal.INSTANCE);
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(
        JRequestParams.DEFAULT_CATEGORY, CmdProperties.INSTANCE,
        JSettings.EXPAND_CHILDS, TreeTstUi.INSTANCE);
  }

  @JModelPart
  public static final class CmdProperties extends JCommand {
    public final static CmdProperties INSTANCE = new CmdProperties();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      JHrefForm href = new JHrefForm(
          FormTstUi.INSTANCE,
          JTarget.CONTENT,
          "UI Test Properties",
          FormTstUi.MenuToolbar.INSTANCE,
          FormTstUi.MenuActionbar.INSTANCE);
      href.putRequestParam(JRequestParams.TYPE, TypeTstAllNew.INSTANCE.getName());
      href.putRequestParam(JRequestParams.POLICY, PolicyTstAll.INSTANCE.getName());

      return href;
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Properties";
    }
  }

  @JModelPart
  public static final class CmdPortal extends JCommand {
    public final static CmdPortal INSTANCE = new CmdPortal();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefPortal(PortalTstUi.INSTANCE, JTarget.CONTENT);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Portal";
    }
  }
}
