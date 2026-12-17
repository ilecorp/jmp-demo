package ru.demo.jmp.supply.schema.ui.table;

import ru.demo.jmp.supply.schema.select.SelectExpandAssetBranchNodesCategory;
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
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableAssetNodesCategory extends JTable<SelectExpandAssetBranchNodesCategory.Connection> {
  public final static TableAssetNodesCategory INSTANCE = new TableAssetNodesCategory();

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

    fields.put(BasicFullCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.CodeOfManufacturer"))
        .setEditable(false));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.FullTitle"))
        .setEditable(false));

    fields.put(BasicOriginated.INSTANCE, JField.builder()
        .setLabel(BasicOriginated.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JDatetime)
        .setColumnWidth(300)
        .setEditable(false));

    return fields;
  }

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectExpandAssetBranchNodesCategory.Connection jsl) {
    JRowValues columnValues = new JRowValues();

    SelectExpandAssetBranchNodesCategory jslr = jsl.getRelated();

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jslr.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jslr.getTitle()));
    columnValues.put(BasicFullCode.INSTANCE, () -> new JInput(jslr.getFullCode()));
    columnValues.put(BasicFullTitle.INSTANCE, () -> new JInput(jslr.getFullTitle()));

    columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(jsl.getOriginated().toString()));

    return new JRow(
        jslr.getId(),
        jslr.getCode(),
        jslr.getTitle(),
        columnValues);
  }
}
