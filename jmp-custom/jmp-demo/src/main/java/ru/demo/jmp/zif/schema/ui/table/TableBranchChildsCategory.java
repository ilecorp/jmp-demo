package ru.demo.jmp.zif.schema.ui.table;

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
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;
import ru.ilecorp.jmp.core.schema.select.expand.SelectExpandFancyTree;

@JModelPart
public class TableBranchChildsCategory extends JTable<SelectExpandFancyTree.Connection> {
  public final static TableBranchChildsCategory INSTANCE = new TableBranchChildsCategory();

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
