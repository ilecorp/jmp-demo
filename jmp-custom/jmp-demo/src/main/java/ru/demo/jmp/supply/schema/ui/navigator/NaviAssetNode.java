package ru.demo.jmp.supply.schema.ui.navigator;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.supply.schema.filetype.FileTypePDFAssemblyView;
import ru.demo.jmp.supply.schema.policy.PolicyAssetNode;
import ru.demo.jmp.supply.schema.policy.PolicyAssetPart;
import ru.demo.jmp.supply.schema.relationship.RelAssetPart;
import ru.demo.jmp.supply.schema.select.SelectAssemblyPart;
import ru.demo.jmp.supply.schema.type.TypeAssetNode;
import ru.demo.jmp.supply.schema.type.TypeAssetPart;
import ru.demo.jmp.supply.schema.ui.command.CmdPDFLinks;
import ru.demo.jmp.supply.schema.ui.form.FormAssetNodePartCreate;
import ru.demo.jmp.supply.schema.ui.form.FormAssetNodeView;
import ru.demo.jmp.supply.schema.ui.table.TableAssemblyParts;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJQueryResult;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JFile;
import ru.ilecorp.jmp.core.domain.JQueryResult;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAddRow;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFilesCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;

@JModelPart
public class NaviAssetNode extends JMenu {

  public final static NaviAssetNode INSTANCE = new NaviAssetNode();

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        NaviAssetNode.CmdPortal.INSTANCE,
        NaviAssetNode.CmdProperties.INSTANCE,
        CmdObjectFilesCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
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

  @JModelPart
  public static class CmdPortal extends JCommand {
    public final static CmdPortal INSTANCE = new CmdPortal();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefPortal(NaviAssetNode.PortalCategory.INSTANCE, JTarget.CONTENT);

    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.Label.AssemblyComponents");
    }
  }

  @JModelPart
  public static class PortalCategory extends JPortal {
    public final static PortalCategory INSTANCE = new PortalCategory();

    @Override
    public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
      JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

      List<JFile> files = domainObject.selectFiles(ctx, FileTypePDFAssemblyView.INSTANCE);

      String fid = null;
      if (!files.isEmpty())
        fid = files.get(0).id().toString();

      return List.of(
          new Row("100%",
              new Channel("50%",
                  NaviAssetNode.CmdParts.INSTANCE),
              new Channel("50%",
                  JRequestParams.of(JRequestParams.OID, domainObject.getId().toString(), JRequestParams.FID, fid),
                  CmdPDFLinks.INSTANCE)));
    }
  }

  @JModelPart
  public static class CmdPartsAndFiles extends JCommand {
    public final static CmdPartsAndFiles INSTANCE = new CmdPartsAndFiles();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefPortal(NaviAssetNode.PortalPartsAndFiles.INSTANCE, JTarget.CONTENT);

    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.Label.AssemblyComponents");
    }
  }

  @JModelPart
  public static class PortalPartsAndFiles extends JPortal {
    public final static PortalPartsAndFiles INSTANCE = new PortalPartsAndFiles();

    @Override
    public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
      return List.of(
          new Row("50%", new Channel("100%",
              NaviAssetNode.CmdParts.INSTANCE)),
          new Row("50%", new Channel("100%",
              CmdObjectFilesCategory.INSTANCE)));
    }
  }

  @JModelPart
  public static class CmdParts extends JCommand {
    public final static CmdParts INSTANCE = new CmdParts();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(TableAssemblyParts.INSTANCE, JTarget.CONTENT,
          NaviAssetNode.MenuItemPartsActions.INSTANCE,
          null, NaviAssetNode.InquiryPartsCategory.INSTANCE, RowSelection.MULTI)
          .putRequestParam(JRequestParams.EXPAND_COLUMN_KEY, BasicTitle.INSTANCE.getName());

    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.Label.AssemblyComponents");
    }
  }

  @JModelPart
  public static class MenuItemPartsActions extends JMenu {
    public final static MenuItemPartsActions INSTANCE = new MenuItemPartsActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          NaviAssetNode.CmdAssetItemCreate.INSTANCE,
          NaviAssetNode.CmdAssertPartCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE);
    }
  }

  @JModelPart
  public static class CmdAssetItemCreate extends JCommand {
    public final static CmdAssetItemCreate INSTANCE = new CmdAssetItemCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormAssetNodePartCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.supply.label.AssetNodeCreate"),
          null,
          NaviAssetNode.MenuItemPartCreateActionbar.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeAssetNode.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicyAssetNode.INSTANCE.getName())
          .putRequestParam(JRequestParams.SUB_HEADER, TypeAssetNode.INSTANCE.getLabel(ctx));
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.label.AssetNodeCreate");
    }
  }

  @JModelPart
  public static class CmdAssertPartCreate extends JCommand {
    public final static CmdAssertPartCreate INSTANCE = new CmdAssertPartCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormAssetNodePartCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.supply.label.AssetPartCreate"),
          null,
          NaviAssetNode.MenuItemPartCreateActionbar.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeAssetPart.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicyAssetPart.INSTANCE.getName())
          .putRequestParam(JRequestParams.SUB_HEADER, TypeAssetPart.INSTANCE.getLabel(ctx));
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.supply.label.AssetPartCreate");
    }
  }

  @JModelPart
  public static class MenuItemPartCreateActionbar extends JMenu {
    public final static MenuItemPartCreateActionbar INSTANCE = new MenuItemPartCreateActionbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateAddRow.INSTANCE);
    }
  }

  @JModelPart
  public static class InquiryPartsCategory extends JInquiry {
    public final static InquiryPartsCategory INSTANCE = new InquiryPartsCategory();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject assemblyItem = new JDomainObject(requestParams.getRequiredOID());

      List<SelectAssemblyPart.JSEConnection> results = assemblyItem.expand(ctx,
          Set.of(RelAssetPart.INSTANCE),
          Set.of(TypeAssetNode.INSTANCE, TypeAssetPart.INSTANCE),
          JDirection.TO, 0, SelectAssemblyPart.JSEConnection.class,
          null, null,
          0);

      return new JQueryResult(results);
    }
  }
}
