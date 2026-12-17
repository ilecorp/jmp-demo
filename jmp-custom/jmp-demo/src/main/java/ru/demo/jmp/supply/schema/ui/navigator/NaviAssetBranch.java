package ru.demo.jmp.supply.schema.ui.navigator;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.supply.schema.policy.PolicyAssetBranch;
import ru.demo.jmp.supply.schema.policy.PolicyAssetNode;
import ru.demo.jmp.supply.schema.relationship.RelAssertBranch;
import ru.demo.jmp.supply.schema.relationship.RelAssertBranchItem;
import ru.demo.jmp.supply.schema.select.SelectExpandAssertBranch;
import ru.demo.jmp.supply.schema.select.SelectExpandAssetBranchNodesCategory;
import ru.demo.jmp.supply.schema.type.TypeAssetBranch;
import ru.demo.jmp.supply.schema.type.TypeAssetNode;
import ru.demo.jmp.supply.schema.type.TypeAssetRoot;
import ru.demo.jmp.supply.schema.ui.form.FormAssetBranchCreate;
import ru.demo.jmp.supply.schema.ui.form.FormAssetBranchNodeCreate;
import ru.demo.jmp.supply.schema.ui.form.FormAssetBranchView;
import ru.demo.jmp.supply.schema.ui.table.TableAssetNodesCategory;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JFancyTree;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JTree;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJQueryResult;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryResult;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;
import ru.ilecorp.jmp.core.schema.select.expand.SelectExpandFancyTree;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAndOpenNav;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateRefreshOpenerAndFancyTree;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemoveAndRefreshFancyTree;

@JModelPart
public class NaviAssetBranch extends JMenu {
  public final static NaviAssetBranch INSTANCE = new NaviAssetBranch();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        NaviAssetBranch.CmdAssetNodesCategory.INSTANCE,
        NaviAssetBranch.CmdProperties.INSTANCE,
        NaviAssetBranch.CmdAssetBranchesCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(
        JRequestParams.DEFAULT_CATEGORY, NaviAssetBranch.CmdAssetBranchesCategory.INSTANCE,
        JSettings.EXPAND_CHILDS, NaviAssetBranch.TreeChilds.INSTANCE);
  }

  @JModelPart
  public static class CmdProperties extends JCommand {
    public final static CmdProperties INSTANCE = new CmdProperties();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormAssetBranchView.INSTANCE,
          JTarget.CONTENT,
          null,
          NaviAssetBranch.MenuPropertiesToolbar.INSTANCE,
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

      SelectExpandAssertBranch tree = domainObject.expandWithRoot(
          ctx,
          Set.of(RelAssertBranch.INSTANCE),
          Set.of(),
          JDirection.TO,
          1,
          SelectExpandAssertBranch.class,
          null, null,
          0);

      tree.sortConnectionsBy(conn -> conn.getRelated().getDisplay());

      return tree.getFancyTree(
          e -> e.getId().toString(),
          SelectExpandAssertBranch::getCode,
          SelectExpandAssertBranch::getDisplay,
          SelectExpandAssertBranch::getId,
          e -> null,
          e -> JRequestParams.of(JRequestParams.DEFAULT_CATEGORY,
              // если нет дочерних веток, показываем категорию с узлами оборудования, иначе
              // категорию с подветками
              e.getToRelated() != null && !e.getToRelated().isEmpty()
                  ? NaviAssetBranch.CmdAssetBranchesCategory.INSTANCE
                  : NaviAssetBranch.CmdAssetNodesCategory.INSTANCE));
    }
  }

  @JModelPart
  public static class CmdAssetNodesCategory extends JCommand {
    public final static CmdAssetNodesCategory INSTANCE = new CmdAssetNodesCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(TableAssetNodesCategory.INSTANCE, JTarget.CONTENT,
          NaviAssetBranch.MenuVehicleCategoryToolbar.INSTANCE,
          null, NaviAssetBranch.InquiryBranchVehiclesCategory.INSTANCE, RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.Label.AssemblyComponents");
    }
  }

  @JModelPart
  public static class MenuVehicleCategoryToolbar extends JMenu {
    public final static MenuVehicleCategoryToolbar INSTANCE = new MenuVehicleCategoryToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          NaviAssetBranch.CmdAssetNodeCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE);
    }
  }

  @JModelPart
  public static class CmdAssetNodeCreate extends JCommand {
    public final static CmdAssetNodeCreate INSTANCE = new CmdAssetNodeCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormAssetBranchNodeCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create"),
          null,
          NaviAssetBranch.MenuBranchChildCreateActions.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeAssetNode.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicyAssetNode.INSTANCE.getName())
          .putRequestParam(JRequestParams.SUB_HEADER, TypeAssetNode.INSTANCE.getLabel(ctx));
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.create");
    }

  }

  @JModelPart
  public static class MenuAssertNodesCreateActions extends JMenu {
    public final static MenuAssertNodesCreateActions INSTANCE = new MenuAssertNodesCreateActions();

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

      List<SelectExpandAssetBranchNodesCategory.Connection> results = branchDO.expand(ctx,
          Set.of(RelAssertBranchItem.INSTANCE),
          Set.of(TypeAssetNode.INSTANCE),
          JDirection.TO, 1, SelectExpandAssetBranchNodesCategory.Connection.class,
          null, null,
          0);

      return new JQueryResult(results);
    }
  }

  @JModelPart
  public static class CmdAssetBranchesCategory extends JCommand {
    public final static CmdAssetBranchesCategory INSTANCE = new CmdAssetBranchesCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(NaviAssetBranch.TableAssertBranchesCategory.INSTANCE, JTarget.CONTENT,
          NaviAssetBranch.MenuChildsCategoryActions.INSTANCE,
          null, NaviAssetBranch.InquiryAssetBranchesCategory.INSTANCE, RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.Label.SubBranches");
    }
  }

  @JModelPart
  public static class TableAssertBranchesCategory extends JTable<SelectExpandFancyTree.Connection> {
    public final static TableAssertBranchesCategory INSTANCE = new TableAssertBranchesCategory();

    @Override
    public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JFields fields = new JFields();

      fields.put(BasicCode.INSTANCE, JField.builder()
          .setLabel(BasicCode.INSTANCE.getLabel(ctx))
          .setEditable(false)
          .setRenderComponent(JField.RCell.JLink)
          .setHref(new JHrefNavigator(JTarget.TOP)));

      fields.put(BasicTitle.INSTANCE, JField.builder()
          .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
          .setEditable(false));

      return fields;
    }

    @Override
    public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
        SelectExpandFancyTree.Connection jsl) {

      SelectExpandFancyTree jslRelated = jsl.getRelated();

      JRowValues columnValues = new JRowValues();
      columnValues.put(BasicType.INSTANCE, () -> new JInput(jslRelated.getType().getLabel(ctx)));

      columnValues.put(BasicCode.INSTANCE, () -> new JInput(jslRelated.getCode()));
      columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jslRelated.getTitle()));

      return new JRow(
          jslRelated.getId(),
          jslRelated.getCode(),
          jslRelated.getTitle(),
          columnValues);
    }
  }

  @JModelPart
  public static class InquiryAssetBranchesCategory extends JInquiry {
    public final static InquiryAssetBranchesCategory INSTANCE = new InquiryAssetBranchesCategory();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject branchDO = new JDomainObject(requestParams.getRequiredOID());

      List<SelectExpandFancyTree.Connection> results = branchDO.expand(ctx, Set.of(RelAssertBranch.INSTANCE),
          Set.of(TypeAssetRoot.INSTANCE, TypeAssetBranch.INSTANCE),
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
          NaviAssetBranch.CmdAssertBranchChildCreate.INSTANCE,
          CmdTableRowsRemoveAndRefreshFancyTree.INSTANCE);
    }
  }

  @JModelPart
  public static class CmdAssertBranchChildCreate extends JCommand {
    public final static CmdAssertBranchChildCreate INSTANCE = new CmdAssertBranchChildCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormAssetBranchCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create"),
          null,
          NaviAssetBranch.MenuBranchChildCreateActions.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeAssetBranch.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicyAssetBranch.INSTANCE.getName())
          .putRequestParam(JRequestParams.SUB_HEADER, TypeAssetBranch.INSTANCE.getLabel(ctx));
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
