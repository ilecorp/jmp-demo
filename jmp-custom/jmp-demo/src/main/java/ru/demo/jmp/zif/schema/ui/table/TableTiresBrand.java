package ru.demo.jmp.zif.schema.ui.table;

import ru.demo.jmp.zif.schema.attribute.AttrTireAcceptablePressure;
import ru.demo.jmp.zif.schema.select.SelectTireBrand;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableTiresBrand extends JTable<SelectTireBrand> {
  public final static TableTiresBrand INSTANCE = new TableTiresBrand();

  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(AttrTireAcceptablePressure.INSTANCE, JField.builder()
        .setLabel(AttrTireAcceptablePressure.INSTANCE.getLabel(ctx))
        .setEditable(false));

    return fields;
  }

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectTireBrand jsl) {
    JRowValues columnValues = new JRowValues();

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jsl.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jsl.getTitle()));
    columnValues.put(AttrTireAcceptablePressure.INSTANCE, () -> new JInput(jsl.getPressure().getDisplayValue()));

    return new JRow(
        jsl.getId(),
        jsl.getCode(),
        jsl.getTitle(),
        columnValues);
  }
}
