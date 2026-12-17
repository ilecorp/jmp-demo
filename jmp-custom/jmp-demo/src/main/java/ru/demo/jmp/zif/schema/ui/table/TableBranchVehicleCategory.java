package ru.demo.jmp.zif.schema.ui.table;

import java.util.ArrayList;
import java.util.List;

import ru.demo.jmp.zif.schema.relationship.RelVehicleResponsible;
import ru.demo.jmp.zif.schema.select.SelectExpandBranchVehicleCategory;
import ru.demo.jmp.zif.schema.select.SelectExpandBranchVehicleCategory.SelectResponsibleConnection;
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
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableBranchVehicleCategory extends JTable<SelectExpandBranchVehicleCategory.Connection> {
  public final static TableBranchVehicleCategory INSTANCE = new TableBranchVehicleCategory();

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

    fields.put(BasicFullCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.VIN"))
        .setEditable(false));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.RegNumber"))
        .setEditable(false));

    fields.put(RelVehicleResponsible.INSTANCE, JField.builder()
        .setLabel(RelVehicleResponsible.INSTANCE.getLabel(ctx))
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
      SelectExpandBranchVehicleCategory.Connection jsl) {
    JRowValues columnValues = new JRowValues();

    SelectExpandBranchVehicleCategory jslRelated = jsl.getRelated();

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jslRelated.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jslRelated.getTitle()));
    columnValues.put(BasicFullCode.INSTANCE, () -> new JInput(jslRelated.getFullCode()));
    columnValues.put(BasicFullTitle.INSTANCE, () -> new JInput(jslRelated.getFullTitle()));
    columnValues.put(RelVehicleResponsible.INSTANCE, () -> {
      List<JValue> values = new ArrayList<>(jslRelated.getResponsibleList().size());
      for (SelectResponsibleConnection responsible : jslRelated.getResponsibleList()) {
        values.add(new JValue(responsible.getRelated().getLogin(), responsible.getRelated().getDisplay(),
            responsible.getRelated().getId(),
            responsible.getId()));
      }

      return new JInput(values);
    });
    columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(jsl.getOriginated().toString()));

    return new JRow(
        jslRelated.getId(),
        jslRelated.getCode(),
        jslRelated.getTitle(),
        columnValues);
  }
}
