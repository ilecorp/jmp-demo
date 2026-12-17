package ru.demo.jmp.zif.schema.ui.table;

import ru.demo.jmp.zif.schema.attribute.AttrTireAcceptablePressure;
import ru.demo.jmp.zif.schema.attribute.AttrTireInstall;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementFact;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementPlan;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementReason;
import ru.demo.jmp.zif.schema.relationship.RelTireBrand;
import ru.demo.jmp.zif.schema.select.SelectExpandVehicleTires;
import ru.demo.jmp.zif.schema.select.SelectExpandVehicleTires.ConnectionBrand;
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
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;

@JModelPart
public class TableTireReplacementHistoryCategory extends JTable<SelectExpandVehicleTires> {
  public final static TableTireReplacementHistoryCategory INSTANCE = new TableTireReplacementHistoryCategory();

  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicRelease.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.Replacement"))
        .setEditable(true)
        .setColumnWidth(75)
        .setRequired(true));

    fields.put(RelTireBrand.INSTANCE, JField.builder()
        .setLabel(RelTireBrand.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true));

    /*
     * fields.put(ATRTireAcceptablePressure.ATTRIBUTE, JField.builder()
     * .setLabel(ATRTireAcceptablePressure.ATTRIBUTE.getLabel(ctx))
     * .setEditable(false)
     * .setRequired(false));
     */

    fields.put(AttrTireInstall.INSTANCE, JField.builder()
        .setLabel(AttrTireInstall.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate));

    fields.put(AttrTireReplacementPlan.INSTANCE, JField.builder()
        .setLabel(AttrTireReplacementPlan.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate));

    fields.put(AttrTireReplacementFact.INSTANCE, JField.builder()
        .setLabel(AttrTireReplacementFact.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JDate));

    fields.put(AttrTireReplacementReason.INSTANCE, JField.builder()
        .setLabel(AttrTireReplacementReason.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false));

    return fields;
  }

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectExpandVehicleTires jsl) {
    JRowValues columnValues = new JRowValues();

    columnValues.put(BasicRelease.INSTANCE, () -> new JInput(jsl.getRelease().toString()));

    columnValues.put(RelTireBrand.INSTANCE, () -> {
      if (jsl.getTireBrand() != null && jsl.getTireBrand().size() > 0) {
        ConnectionBrand brand = jsl.getTireBrand().get(0);

        return new JInput(brand.getRelated().getTitle(),
            brand.getRelated().getId(), brand.getId());
      } else {
        return new JInput();
      }
    });
    columnValues.put(AttrTireAcceptablePressure.INSTANCE, () -> {
      if (jsl.getTireBrand() != null && jsl.getTireBrand().size() > 0) {
        ConnectionBrand brand = jsl.getTireBrand().get(0);

        return new JInput(brand.getRelated().getPressure().getDisplayValue());
      } else {
        return new JInput();
      }
    });

    columnValues.put(AttrTireInstall.INSTANCE, () -> new JInput(jsl.getInstall().toString()));
    columnValues.put(AttrTireReplacementPlan.INSTANCE, () -> new JInput(jsl.getReplacementPlan().toString()));
    columnValues.put(AttrTireReplacementFact.INSTANCE, () -> new JInput(jsl.getReplacementFact().toString()));
    columnValues.put(AttrTireReplacementReason.INSTANCE, () -> new JInput(jsl.getReplacementReason()));

    return new JRow(
        jsl.getId(),
        jsl.getCode(),
        jsl.getCode(),
        columnValues);
  }
}
