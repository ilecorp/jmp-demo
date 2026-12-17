package ru.demo.jmp.td.schema.ui.navigator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import ru.demo.jmp.td.schema.policy.PolicySetOfDocuments;
import ru.demo.jmp.td.schema.relationship.RelDocument;
import ru.demo.jmp.td.schema.relationship.RelProjectSet;
import ru.demo.jmp.td.schema.relationship.RelSetOfDocumentsResponsible;
import ru.demo.jmp.td.schema.select.SelectProjectChildSetsExpand;
import ru.demo.jmp.td.schema.select.SelectProjectChildSetsExpand.Responsible;
import ru.demo.jmp.td.schema.type.TypeDocuments;
import ru.demo.jmp.td.schema.type.TypeSetOfDocuments;
import ru.demo.jmp.td.schema.ui.form.FormDocProjectView;
import ru.demo.jmp.td.schema.ui.form.FormProjectSetOfDocumentsCreate;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJQueryResult;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicReleaseIsLast;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAddRow;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFullJsonCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectHistoryCategory;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuPromoteDemoteGeneric;

@JModelPart
public class NaviDocProject extends JMenu {
  public final static NaviDocProject INSTANCE = new NaviDocProject();

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Categories";
  }

  @Override
  public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
    return List.of(
        CmdPropertiesCategory.INSTANCE,
        ChildSetOfDocumentsCategory.INSTANCE,
        ChildSetOfDocumentsCategoryExpand.INSTANCE,
        CmdObjectHistoryCategory.INSTANCE,
        CmdObjectFullJsonCategory.INSTANCE);
  }

  @JModelPart
  public static class CmdPropertiesCategory extends JCommand {
    public final static CmdPropertiesCategory INSTANCE = new CmdPropertiesCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(FormDocProjectView.INSTANCE, JTarget.CONTENT, null,
          MenuPropertiesToolbar.INSTANCE, null);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.properties");
    }
  }

  @JModelPart
  public static class ChildSetOfDocumentsCategory extends JCommand {
    public final static ChildSetOfDocumentsCategory INSTANCE = new ChildSetOfDocumentsCategory();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(NaviDocProject.TableSetOfDocumentsCategory.INSTANCE, JTarget.CONTENT,
          MenuSetOfDocumentsActions.INSTANCE,
          null, NaviDocProject.InquiryProjectSetOfDocumentsCategory.INSTANCE, RowSelection.MULTI);
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.tdedemo.Label.SetOfDocuments");
    }
  }

  @JModelPart
  public static class ChildSetOfDocumentsCategoryExpand extends JCommand {
    public final static ChildSetOfDocumentsCategoryExpand INSTANCE = new ChildSetOfDocumentsCategoryExpand();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefTable(NaviDocProject.TableSetOfDocumentsCategory.INSTANCE, JTarget.CONTENT,
          MenuSetOfDocumentsActions.INSTANCE,
          null, NaviDocProject.InquiryProjectSetOfDocumentsCategory2.INSTANCE, RowSelection.MULTI)
          .putRequestParam(JRequestParams.EXPAND_COLUMN_KEY, BasicCode.INSTANCE.getName());
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.tdedemo.Label.SetAndDocuments");
    }
  }

  @JModelPart
  public static class InquirySetDocumentsExpand extends JInquiry {
    public final static InquirySetDocumentsExpand INSTANCE = new InquirySetDocumentsExpand();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      List<SelectProjectChildSetsExpand.Connection> results = new JDomainObject(requestParams.getRequiredOID())
          .expand(
              ctx,
              Set.of(RelDocument.INSTANCE),
              Set.of(TypeDocuments.INSTANCE),
              JDirection.TO, 1, SelectProjectChildSetsExpand.Connection.class,
              null, null,
              0);

      results.sort(Comparator.comparingLong(
          v -> NaviSetOfDocuments.InquiryChildDocuments.TARGET_ORDER_MAP.getOrDefault(v.getRelated().getType(),
              99)));

      return new JQueryResult(results);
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
  public static class MenuSetOfDocumentsActions extends JMenu {
    public final static MenuSetOfDocumentsActions INSTANCE = new MenuSetOfDocumentsActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          SetOfDocumentsCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE,
          MenuPromoteDemoteGeneric.INSTANCE);
    }
  }

  @JModelPart
  public static class SetOfDocumentsCreate extends JCommand {
    public final static SetOfDocumentsCreate INSTANCE = new SetOfDocumentsCreate();

    @Override
    public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
      return new JHrefForm(
          FormProjectSetOfDocumentsCreate.INSTANCE,
          JTarget.RIGHT,
          ctx.getMessage("ru.common.jmp.label.create"),
          null,
          MenuSetOfDocumentActionbar.INSTANCE)
          .setMode(JHrefForm.Mode.edit)
          .putRequestParam(JRequestParams.TYPE, TypeSetOfDocuments.INSTANCE.getName())
          .putRequestParam(JRequestParams.POLICY, PolicySetOfDocuments.INSTANCE.getName())
          .putRequestParam(JRequestParams.SUB_HEADER, TypeSetOfDocuments.INSTANCE.getLabel(ctx));
    }

    @Override
    public String resolveLabel(JContext ctx, JRequestParams requestParams) {
      return ctx.getMessage("ru.common.jmp.label.create");
    }
  }

  @JModelPart
  public static class MenuSetOfDocumentActionbar extends JMenu {
    public final static MenuSetOfDocumentActionbar INSTANCE = new MenuSetOfDocumentActionbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdFormSubmitCreateAddRow.INSTANCE);
    }
  }

  @JModelPart
  public static class TableSetOfDocumentsCategory extends JTable<SelectProjectChildSetsExpand.Connection> {
    public final static TableSetOfDocumentsCategory INSTANCE = new TableSetOfDocumentsCategory();

    public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JFields fields = new JFields();

      fields.put(BasicCode.INSTANCE, JField.builder()
          .setLabel(BasicCode.INSTANCE.getLabel(ctx))
          .setEditable(false)
          .setColumnWidth(400)
          .setRenderComponent(JField.RCell.JLink)
          .setHref(new JHrefNavigator(JTarget.TOP)));

      requestParams.getOptionalParam(JSettings.EXPAND_CHILDS).ifPresent(v -> {
        fields.put(BasicType.INSTANCE, JField.builder()
            .setLabel(BasicType.INSTANCE.getLabel(ctx))
            .setEditable(false));
      });

      fields.put(BasicRelease.INSTANCE, JField.builder()
          .setLabel(ctx.getMessage("ru.common.jmp.label.revision"))
          .setEditable(false));

      fields.put(BasicTitle.INSTANCE, JField.builder()
          .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(BasicDescription.INSTANCE, JField.builder()
          .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(RelSetOfDocumentsResponsible.INSTANCE, JField.builder()
          .setLabel(RelSetOfDocumentsResponsible.INSTANCE.getLabel(ctx))
          .setHref(new JHrefNavigator(JTarget.TOP))
          .setEditable(false));

      fields.put(BasicPolicyState.INSTANCE, JField.builder()
          .setLabel(BasicPolicyState.INSTANCE.getLabel(ctx))
          .setEditable(false));

      fields.put(BasicOriginated.INSTANCE, JField.builder()
          .setLabel(BasicOriginated.INSTANCE.getLabel(ctx))
          .setRenderComponent(JField.R.JDatetime)
          .setColumnWidth(300)
          .setEditable(false));

      return fields;
    }

    @Override
    public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
        SelectProjectChildSetsExpand.Connection jsl) {
      JRowValues columnValues = new JRowValues();

      SelectProjectChildSetsExpand related = jsl.getRelated();

      columnValues.put(BasicCode.INSTANCE, () -> new JInput(related.getCode()));
      columnValues.put(BasicRelease.INSTANCE, () -> new JInput(related.getRelease()));
      columnValues.put(BasicType.INSTANCE, () -> new JInput(related.getType().getLabel(ctx)));
      columnValues.put(BasicTitle.INSTANCE, () -> new JInput(related.getTitle()));
      columnValues.put(BasicDescription.INSTANCE, () -> new JInput(related.getDescription()));
      columnValues.put(RelSetOfDocumentsResponsible.INSTANCE, () -> {
        List<JValue> values = new ArrayList<>(related.getResponsible().size());
        for (Responsible responsible : related.getResponsible()) {
          values.add(new JValue(responsible.getRelated().getLogin(), responsible.getRelated().getDisplay(),
              responsible.getRelated().getId(),
              responsible.getId()));
        }

        return new JInput(values);
      });

      columnValues.put(BasicPolicyState.INSTANCE,
          new JInput(related.computeStatesLabel(ctx)));

      columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(related.getOriginated().toString()));

      return new JRow(
          related.getId(),
          jsl.getId(),
          related.getCode(),
          related.getTitle(),
          related.getConnections().isEmpty() ? new ArrayList<>()
              : related.getConnections().stream().map(c -> this.resolveRow(ctx, requestParams, requestBody, c))
                  .toList(),
          columnValues);
    }

    @Override
    public JRow refreshRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, JRow row) {
      SelectProjectChildSetsExpand o = new JDomainObject(row.getOid()).select(ctx, SelectProjectChildSetsExpand.class);

      SelectProjectChildSetsExpand.Connection jsl = new SelectProjectChildSetsExpand.Connection();
      jsl.setRelated(o);
      jsl.setId(row.getCid());
      return resolveRow(ctx, requestParams, requestBody, jsl);
    }

  }

  @JModelPart
  public static class InquiryProjectSetOfDocumentsCategory extends JInquiry {
    public final static InquiryProjectSetOfDocumentsCategory INSTANCE = new InquiryProjectSetOfDocumentsCategory();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject projectDO = new JDomainObject(requestParams.getRequiredOID());

      List<SelectProjectChildSetsExpand.Connection> results = projectDO.expand(ctx,
          Set.of(RelProjectSet.INSTANCE), Set.of(TypeSetOfDocuments.INSTANCE),
          JDirection.TO, 1, SelectProjectChildSetsExpand.Connection.class,
          null, JSearch.builder().and(BasicReleaseIsLast.INSTANCE, JQ.EQ, true).build(),
          0);

      return new JQueryResult(results);
    }
  }

  @JModelPart
  public static class InquiryProjectSetOfDocumentsCategory2 extends JInquiry {
    public final static InquiryProjectSetOfDocumentsCategory2 INSTANCE = new InquiryProjectSetOfDocumentsCategory2();

    @Override
    public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JDomainObject projectDO = new JDomainObject(requestParams.getRequiredOID());

      List<SelectProjectChildSetsExpand.Connection> results = projectDO.expand(ctx,
          Set.of(RelProjectSet.INSTANCE, RelDocument.INSTANCE),
          Set.of(TypeSetOfDocuments.INSTANCE, TypeDocuments.INSTANCE),
          JDirection.TO, 0, SelectProjectChildSetsExpand.Connection.class,
          null, JSearch.builder().and(BasicReleaseIsLast.INSTANCE, JQ.EQ, true).build(),
          0);

      return new JQueryResult(results);
    }
  }
}
