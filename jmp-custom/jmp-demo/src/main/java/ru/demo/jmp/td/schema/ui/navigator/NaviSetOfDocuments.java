package ru.demo.jmp.td.schema.ui.navigator;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import ru.demo.jmp.td.schema.attribute.AttrNumberOfSheets;
import ru.demo.jmp.td.schema.relationship.RelDocument;
import ru.demo.jmp.td.schema.select.SelectSetChildDocumentsExpand;
import ru.demo.jmp.td.schema.type.TypeDocuments;
import ru.demo.jmp.td.schema.type.TypeDraw;
import ru.demo.jmp.td.schema.type.TypeEstimate;
import ru.demo.jmp.td.schema.type.TypeSpec;
import ru.demo.jmp.td.schema.ui.form.FormSetOfDocumentsView;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJQueryResult;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryResult;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicModified;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFilesCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectRevisionsCategory;

@JModelPart
public class NaviSetOfDocuments extends JMenu {
  public final static NaviSetOfDocuments INSTANCE = new NaviSetOfDocuments();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Categories";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdPropertiesCategory.INSTANCE,
        PropertiesPortal.INSTANCE,
        ChildDocumentsCategory.INSTANCE,
        CmdObjectRevisionsCategory.INSTANCE,
        CmdObjectFilesCategory.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @JModelPart
  public static class CmdPropertiesCategory extends JCommand {
    public final static CmdPropertiesCategory INSTANCE = new CmdPropertiesCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(FormSetOfDocumentsView.INSTANCE, JTarget.CONTENT, null,
          MenuPropertiesToolbar.INSTANCE, null);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.properties");
    }
  }

  @JModelPart
  public static class PropertiesPortal extends JCommand {
    public final static PropertiesPortal INSTANCE = new PropertiesPortal();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefPortal(Portal.INSTANCE, JTarget.CONTENT);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return "Портал";
    }
  }

  @JModelPart
  public static class Portal extends JPortal {
    public final static Portal INSTANCE = new Portal();

    @Override
    public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
      return List.of(
          new Row("60%",
              new Channel("50%", CmdPropertiesCategory.INSTANCE, CmdObjectFilesCategory.INSTANCE,
                  ChildDocumentsCategory.INSTANCE),
              new Channel("50%", CmdObjectFilesCategory.INSTANCE)),
          new Row("40%",
              new Channel("100%", ChildDocumentsCategory.INSTANCE)));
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
  public static class ChildDocumentsCategory extends JCommand {
    public final static ChildDocumentsCategory INSTANCE = new ChildDocumentsCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(NaviSetOfDocuments.TableSetOfDocumentsDocumentsCategory.INSTANCE, JTarget.CONTENT,
          null,
          null, NaviSetOfDocuments.InquiryChildDocuments.INSTANCE, RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.tdedemo.Label.Documents");
    }
  }

  @JModelPart
  public static class InquiryChildDocuments extends JInquiry {
    public final static InquiryChildDocuments INSTANCE = new InquiryChildDocuments();

    public static Map<JType, Integer> TARGET_ORDER_MAP = getMap();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      List<SelectSetChildDocumentsExpand.ExpandConnection> results = new JDomainObject(requestParams.getRequiredOID())
          .expand(
              ctx,
              Set.of(RelDocument.INSTANCE),
              Set.of(TypeDocuments.INSTANCE),
              JDirection.TO, 1, SelectSetChildDocumentsExpand.ExpandConnection.class,
              null, null,
              0);

      results.sort(Comparator.comparingLong(v -> TARGET_ORDER_MAP.getOrDefault(v.getRelated().getType(), 99)));

      return new JQueryResult(results);
    }

    private static Map<JType, Integer> getMap() {
      List<JType> targetOrder = List.of(TypeDraw.INSTANCE, TypeSpec.INSTANCE, TypeEstimate.INSTANCE);

      Map<JType, Integer> orderMap = new HashMap<>();
      for (int i = 0; i < targetOrder.size(); i++) {
        orderMap.put(targetOrder.get(i), i);
      }

      return orderMap;
    }
  }

  @JModelPart
  public static final class TableSetOfDocumentsDocumentsCategory
      extends JTable<SelectSetChildDocumentsExpand.ExpandConnection> {
    public final static TableSetOfDocumentsDocumentsCategory INSTANCE = new TableSetOfDocumentsDocumentsCategory();

    public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JFields fields = new JFields();

      fields.put(BasicType.INSTANCE, JField.builder()
          .setLabel(BasicType.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(BasicCode.INSTANCE, JField.builder()
          .setLabel(BasicCode.INSTANCE.getLabel(ctx))
          .setEditable(false)
          .setRenderComponent(JField.RCell.JLink)
          .setHref(new JHrefNavigator(JTarget.TOP)));

      fields.put(BasicTitle.INSTANCE, JField.builder()
          .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(BasicDescription.INSTANCE, JField.builder()
          .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(AttrNumberOfSheets.INSTANCE, JField.builder()
          .setLabel(AttrNumberOfSheets.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(BasicModified.INSTANCE, JField.builder()
          .setLabel(BasicModified.INSTANCE.getLabel(ctx))
          .setRenderComponent(JField.R.JDatetime)
          .setColumnWidth(300)
          .setEditable(false));

      return fields;
    }

    @Override
    public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
        SelectSetChildDocumentsExpand.ExpandConnection o) {

      SelectSetChildDocumentsExpand jsl = o.getRelated();

      JRowValues columnValues = new JRowValues();
      columnValues.put(BasicType.INSTANCE, () -> new JInput(jsl.getType().getLabel(ctx)));
      columnValues.put(BasicCode.INSTANCE, () -> new JInput(jsl.getCode()));
      columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jsl.getTitle()));
      columnValues.put(BasicDescription.INSTANCE, () -> new JInput(jsl.getDescription()));
      columnValues.put(AttrNumberOfSheets.INSTANCE, () -> new JInput(String.valueOf(jsl.getNumberOfSheets())));
      columnValues.put(BasicModified.INSTANCE, () -> new JInput(jsl.getModified().toString()));

      return new JRow(
          jsl.getId(),
          o.getId(),
          jsl.getCode(),
          jsl.getTitle(),
          columnValues);
    }

  }
}
