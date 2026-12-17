package ru.demo.jmp.commons.schema.ui.table;

import ru.demo.jmp.commons.schema.select.SelectProject;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JInput;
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
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableProjectDesk extends JTable<SelectProject> {
  public final static TableProjectDesk INSTANCE = new TableProjectDesk();

  @Override
  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRenderComponent(JField.RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP)));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.short-title"))
        .setEditable(false));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.full-title"))
        .setEditable(false));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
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
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectProject project) {
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicCode.INSTANCE, () -> new JInput(project.getShortCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(project.getTitle()));
    columnValues.put(BasicFullTitle.INSTANCE, () -> new JInput(project.getFullTitle()));
    columnValues.put(BasicDescription.INSTANCE, () -> new JInput(project.getDescription()));
    columnValues.put(BasicPolicyState.INSTANCE, () -> new JInput(project.getState().getLabel(ctx)));
    columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(project.getOriginated().toString()));

    return new JRow(project.getId(), project.getShortCode(), project.getTitle(), columnValues);
  }
}
