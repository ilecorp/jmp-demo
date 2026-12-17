package ru.ilecorp.jmp.schema.ui.menu;

import java.util.List;
import java.util.Set;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryDomain;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.select.SelectTstUi;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;
import ru.ilecorp.jmp.schema.ui.form.FormTstUi;
import ru.ilecorp.jmp.schema.ui.inquiry.InquiryTstUi;
import ru.ilecorp.jmp.schema.ui.navigator.NaviTstUi;
import ru.ilecorp.jmp.schema.ui.portal.PortalTstUi;
import ru.ilecorp.jmp.schema.ui.table.TableTstUi;

@JModelPart
public final class MenuTstUiDesk extends JMenu {
  public final static MenuTstUiDesk INSTANCE = new MenuTstUiDesk();

  private static JHrefForm createFormHref(JTarget target) {
    JHrefForm href = new JHrefForm(
        FormTstUi.INSTANCE,
        target,
        "UI Test Form",
        FormTstUi.MenuToolbar.INSTANCE,
        FormTstUi.MenuActionbar.INSTANCE)
        .setMode(JHrefForm.Mode.edit);
    href.putRequestParam(JRequestParams.TYPE, TypeTstAllNew.INSTANCE.getName());
    href.putRequestParam(JRequestParams.POLICY, PolicyTstAll.INSTANCE.getName());
    href.putRequestParam(JRequestParams.SUB_HEADER, "UI test model");

    return href;
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "UI Test";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdForm.INSTANCE,
        CmdFormRight.INSTANCE,
        CmdTable.INSTANCE,
        CmdCreate.INSTANCE,
        CmdPortal.INSTANCE,
        CmdNavigator.INSTANCE);
  }

  @JModelPart
  public static final class CmdForm extends JCommand {
    public final static CmdForm INSTANCE = new CmdForm();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return createFormHref(JTarget.CONTENT);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Open form";
    }
  }

  @JModelPart
  public static final class CmdFormRight extends JCommand {
    public final static CmdFormRight INSTANCE = new CmdFormRight();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return createFormHref(JTarget.RIGHT);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Open form in RIGHT";
    }
  }

  @JModelPart
  public static final class CmdTable extends JCommand {
    public final static CmdTable INSTANCE = new CmdTable();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      JHrefTable href = new JHrefTable(
          TableTstUi.INSTANCE,
          "UI Test Table",
          JTarget.CONTENT,
          TableTstUi.MenuToolbar.INSTANCE,
          TableTstUi.MenuActionbar.INSTANCE,
          InquiryTstUi.INSTANCE,
          JHrefTable.RowSelection.MULTI);
      href.putRequestParam(JRequestParams.PAGE_SIZE, "3");

      return href;
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Open table";
    }
  }

  @JModelPart
  public static final class CmdCreate extends JCommand {
    public final static CmdCreate INSTANCE = new CmdCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return createFormHref(JTarget.RIGHT);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Create object";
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
      return "Open portal";
    }
  }

  @JModelPart
  public static final class CmdNavigator extends JCommand {
    public final static CmdNavigator INSTANCE = new CmdNavigator();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      JQueryObjectResult result = JDomainObject.query(ctx, JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), true)
          .setWhere(InquiryTstUi.buildWhere())
          .setMapper(SelectTstUi.class)
          .setPageSize(1)
          .setLastReleaseOnly(true)
          .build());
      result.getFirstPage();
      result.getOptionalCaptured().ifPresent(captured -> JQueryDomain.clearSession(ctx,
          (JQueryDomain.Captured) captured));

      return result.getObjects().stream()
          .<JHref>map(object -> new JHrefNavigator(object.getId(), JTarget.TOP))
          .findFirst()
          .orElseGet(() -> new JHrefNavigator(NaviTstUi.INSTANCE, JTarget.TOP));
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Open navigator";
    }
  }
}
