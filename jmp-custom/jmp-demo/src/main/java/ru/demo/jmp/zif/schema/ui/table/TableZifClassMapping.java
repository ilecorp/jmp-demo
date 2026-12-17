package ru.demo.jmp.zif.schema.ui.table;

import ru.demo.jmp.commons.schema.select.SelectMySearch;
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
import ru.ilecorp.jmp.core.schema.basic.BasicID;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;

@JModelPart
public class TableZifClassMapping extends JTable<SelectMySearch> {
  public final static TableZifClassMapping INSTANCE = new TableZifClassMapping();

  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicID.INSTANCE, JField.builder()
        .setLabel(BasicID.INSTANCE.getLabel(ctx))
        .setColumnWidth(350)
        .setEditable(false));

    fields.put(BasicType.INSTANCE, JField.builder()
        .setLabel(BasicType.INSTANCE.getLabel(ctx))
        .setColumnWidth(350)
        .setEditable(false));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(false));

    return fields;
  }

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectMySearch jsl) {
    JRowValues columnValues = new JRowValues();

    columnValues.put(BasicID.INSTANCE, () -> new JInput(jsl.getId().toString()));
    columnValues.put(BasicType.INSTANCE, () -> new JInput(jsl.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jsl.getTitle()));

    return new JRow(
        jsl.getId(),
        jsl.getCode(),
        jsl.getTitle(),
        columnValues);
  }
}
