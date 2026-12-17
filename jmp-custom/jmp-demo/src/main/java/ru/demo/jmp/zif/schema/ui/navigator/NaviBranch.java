package ru.demo.jmp.zif.schema.ui.navigator;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.zif.schema.policy.PolicyBranch;
import ru.demo.jmp.zif.schema.relationship.RelBranchChild;
import ru.demo.jmp.zif.schema.relationship.RelBranchVehicle;
import ru.demo.jmp.zif.schema.select.SelectExpandBranchVehicleCategory;
import ru.demo.jmp.zif.schema.select.SelectExpandZifBranch;
import ru.demo.jmp.zif.schema.type.TypeVehicle;
import ru.demo.jmp.zif.schema.type.TypeZifBranch;
import ru.demo.jmp.zif.schema.type.TypeZifModel;
import ru.demo.jmp.zif.schema.ui.form.FormVehicleDynamicCreate;
import ru.demo.jmp.zif.schema.ui.form.FormZifBranchCreate;
import ru.demo.jmp.zif.schema.ui.form.FormZifBranchView;
import ru.demo.jmp.zif.schema.ui.table.TableBranchChildsCategory;
import ru.demo.jmp.zif.schema.ui.table.TableBranchVehicleCategory;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JFancyTree;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JTree;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJQueryResult;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryResult;
import ru.ilecorp.jmp.core.schema.select.expand.SelectExpandFancyTree;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAndOpenNav;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateRefreshOpenerAndFancyTree;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemoveAndRefreshFancyTree;

@JModelPart
public class NaviBranch extends JMenu {
  public final static NaviBranch INSTANCE = new NaviBranch();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Categories";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        NaviBranch.CmdVehicleCategory.INSTANCE,
        NaviBranch.CmdProperties.INSTANCE,
        NaviBranch.CmdBranchChildsCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(
        JRequestParams.DEFAULT_CATEGORY, NaviBranch.CmdBranchChildsCategory.INSTANCE,
        JSettings.EXPAND_CHILDS, NaviBranch.TreeChilds.INSTANCE);
  }

  @JModelPart
  public static class CmdProperties extends JCommand {
    public final static CmdProperties INSTANCE = new CmdProperties();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormZifBranchView.INSTANCE,
          JTarget.CONTENT,
          null,
          NaviBranch.MenuPropertiesToolbar.INSTANCE,
          null);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.properties");
    }

  }

  @JModelPart
  public static class MenuPropertiesToolbar extends JMenu {
    public final static MenuPropertiesToolbar INSTANCE = new MenuPropertiesToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdObjectFormEnableEdit.INSTANCE);
    }
  }

  @JModelPart
  public static class TreeChilds extends JTree {
    public final static TreeChilds INSTANCE = new TreeChilds();

    @Override
    public JFancyTree resolveTree(JContext ctx, JRequestParams requestParams) {
      JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

      SelectExpandZifBranch tree = domainObject.expandWithRoot(
          ctx,
          Set.of(RelBranchChild.INSTANCE),
          Set.of(),
          JDirection.TO,
          1,
          SelectExpandZifBranch.class,
          null, null,
          0);

      tree.sortConnectionsBy(conn -> conn.getRelated().getDisplay());

      return tree.getFancyTree(
          e -> e.getId().toString(),
          SelectExpandZifBranch::getCode,
          SelectExpandZifBranch::getDisplay,
          SelectExpandZifBranch::getId,
          e -> null,
          e -> JRequestParams.of(JRequestParams.DEFAULT_CATEGORY,
              e.getMapping() != null ? NaviBranch.CmdVehicleCategory.INSTANCE
                  : NaviBranch.CmdBranchChildsCategory.INSTANCE));
    }
  }

  @JModelPart
  public static class CmdVehicleCategory extends JCommand {
    public final static CmdVehicleCategory INSTANCE = new CmdVehicleCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(TableBranchVehicleCategory.INSTANCE, JTarget.CONTENT,
          NaviBranch.MenuVehicleCategoryToolbar.INSTANCE,
          null, NaviBranch.InquiryBranchVehiclesCategory.INSTANCE, RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return TypeVehicle.INSTANCE.getLabel(ctx);
    }
  }

  @JModelPart
  public static class MenuVehicleCategoryToolbar extends JMenu {
    public final static MenuVehicleCategoryToolbar INSTANCE = new MenuVehicleCategoryToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          NaviBranch.CmdBranchVehicleCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE);
    }
  }

  @JModelPart
  public static class CmdBranchVehicleCreate extends JCommand {
    public final static CmdBranchVehicleCreate INSTANCE = new CmdBranchVehicleCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormVehicleDynamicCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create"),
          null,
          NaviBranch.MenuBranchVehicleCreateActions.INSTANCE)
          .setMode(JHrefForm.Mode.edit);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.create");
    }

  }

  @JModelPart
  public static class MenuBranchVehicleCreateActions extends JMenu {
    public final static MenuBranchVehicleCreateActions INSTANCE = new MenuBranchVehicleCreateActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateAndOpenNav.INSTANCE);
    }
  }

  @JModelPart
  public static class InquiryBranchVehiclesCategory extends JInquiry {
    public final static InquiryBranchVehiclesCategory INSTANCE = new InquiryBranchVehiclesCategory();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject branchDO = new JDomainObject(requestParams.getRequiredOID());

      List<SelectExpandBranchVehicleCategory.Connection> results = branchDO.expand(ctx,
          Set.of(RelBranchVehicle.INSTANCE),
          Set.of(TypeVehicle.INSTANCE),
          JDirection.TO, 1, SelectExpandBranchVehicleCategory.Connection.class,
          null, null,
          0);

      return new JQueryResult(results);
    }
  }

  @JModelPart
  public static class CmdBranchChildsCategory extends JCommand {
    public final static CmdBranchChildsCategory INSTANCE = new CmdBranchChildsCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(TableBranchChildsCategory.INSTANCE, JTarget.CONTENT,
          NaviBranch.MenuChildsCategoryActions.INSTANCE,
          null, NaviBranch.InquiryBranchChildsCategory.INSTANCE, RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.zifdemo.Label.SubBranches");
    }
  }

  @JModelPart
  public static class InquiryBranchChildsCategory extends JInquiry {
    public final static InquiryBranchChildsCategory INSTANCE = new InquiryBranchChildsCategory();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject branchDO = new JDomainObject(requestParams.getRequiredOID());

      List<SelectExpandFancyTree.Connection> results = branchDO.expand(ctx, Set.of(RelBranchChild.INSTANCE),
          Set.of(TypeZifModel.INSTANCE, TypeZifBranch.INSTANCE),
          JDirection.TO, 1, SelectExpandFancyTree.Connection.class,
          null, null,
          0);

      return new JQueryResult(results);
    }
  }

  @JModelPart
  public static class MenuChildsCategoryActions extends JMenu {
    public final static MenuChildsCategoryActions INSTANCE = new MenuChildsCategoryActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          NaviBranch.CmdBranchChildCreate.INSTANCE,
          CmdTableRowsRemoveAndRefreshFancyTree.INSTANCE);
    }
  }

  @JModelPart
  public static class CmdBranchChildCreate extends JCommand {
    public final static CmdBranchChildCreate INSTANCE = new CmdBranchChildCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormZifBranchCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create"),
          null,
          NaviBranch.MenuBranchChildCreateActions.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeZifBranch.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicyBranch.INSTANCE.getName())
          .putRequestParam(JRequestParams.SUB_HEADER, TypeZifBranch.INSTANCE.getLabel(ctx));
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.create");
    }

  }

  @JModelPart
  public static class MenuBranchChildCreateActions extends JMenu {
    public final static MenuBranchChildCreateActions INSTANCE = new MenuBranchChildCreateActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateRefreshOpenerAndFancyTree.INSTANCE);
    }
  }
}
