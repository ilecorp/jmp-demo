package ru.demo.jmp.td.schema.ui.table;

import java.util.ArrayList;
import java.util.List;

import ru.demo.jmp.td.schema.attribute.AttrProjectPlanEnd;
import ru.demo.jmp.td.schema.relationship.RelProjectResponsible;
import ru.demo.jmp.td.schema.select.SelectProject;
import ru.demo.jmp.td.schema.select.SelectProject.Responsible;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableProjectsDesk extends JTable<SelectProject> {
  public final static TableProjectsDesk INSTANCE = new TableProjectsDesk();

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

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(RelProjectResponsible.INSTANCE, JField.builder()
        .setLabel(RelProjectResponsible.INSTANCE.getLabel(ctx))
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setEditable(false));

    fields.put(BasicPolicyState.INSTANCE, JField.builder()
        .setLabel(BasicPolicyState.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(AttrProjectPlanEnd.INSTANCE, JField.builder()
        .setLabel(AttrProjectPlanEnd.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JDate)
        .setColumnWidth(300)
        .setEditable(false));
    fields.put(BasicOriginated.INSTANCE, JField.builder()
        .setLabel(BasicOriginated.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JDatetime)
        .setColumnWidth(300)
        .setEditable(false));
    return fields;
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectProject jsl) {
    JRowValues columnValues = new JRowValues();

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jsl.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jsl.getTitle()));
    columnValues.put(BasicDescription.INSTANCE, () -> new JInput(jsl.getDescription()));
    columnValues.put(RelProjectResponsible.INSTANCE, () -> {
      List<JValue> values = new ArrayList<>(jsl.getResponsible().size());
      for (Responsible responsible : jsl.getResponsible()) {
        values.add(new JValue(responsible.getRelated().getLogin(), responsible.getRelated().getDisplay(),
            responsible.getRelated().getId(),
            responsible.getId()));
      }

      return new JInput(values);
    });

    columnValues.put(BasicPolicyState.INSTANCE,
        new JInput(jsl.getState().getLabel(ctx)));

    columnValues.put(AttrProjectPlanEnd.INSTANCE,
        new JInput(jsl.getPlanEnd().toString()));

    columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(jsl.getOriginated().toString()));

    return new JRow(
        jsl.getId(),
        jsl.getCode(),
        jsl.getTitle(),
        columnValues);
  }
}
