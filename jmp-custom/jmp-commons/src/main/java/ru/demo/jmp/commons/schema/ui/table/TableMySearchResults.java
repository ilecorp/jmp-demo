package ru.demo.jmp.commons.schema.ui.table;

import ru.demo.jmp.commons.schema.select.SelectMySearch;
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
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;

@JModelPart
public class TableMySearchResults extends JTable<SelectMySearch> {
  public final static TableMySearchResults INSTANCE = new TableMySearchResults();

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

    fields.put(BasicRelease.INSTANCE, JField.builder()
        .setLabel(BasicRelease.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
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

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectMySearch jsl) {
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicType.INSTANCE, () -> new JInput(jsl.getType().getLabel(ctx)));

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jsl.getCode()));
    columnValues.put(BasicRelease.INSTANCE, () -> new JInput(jsl.getRelease()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jsl.getTitle()));
    columnValues.put(BasicDescription.INSTANCE, () -> new JInput(jsl.getDescription()));
    columnValues.put(BasicPolicyState.INSTANCE,
        new JInput(jsl.getState().getLabel(ctx)));
    columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(jsl.getOriginated().toString()));

    return new JRow(
        jsl.getId(),
        jsl.getCode(),
        jsl.getTitle(),
        columnValues);
  }
}
