package ru.demo.jmp.commons.schema.ui.table;

import ru.demo.jmp.commons.schema.select.SelectCompanyUnitsExpand;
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
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableCompanyUnitsCategory extends JTable<SelectCompanyUnitsExpand.Connection> {
  public final static TableCompanyUnitsCategory INSTANCE = new TableCompanyUnitsCategory();

  @Override
  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.short-title"))
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setRenderComponent(JField.RCell.JLink)
        .setEditable(false));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.full-title"))
        .setEditable(false));

    fields.put(BasicPolicyState.INSTANCE, JField.builder()
        .setLabel(BasicPolicyState.INSTANCE.getLabel(ctx))
        .setEditable(false));

    return fields;
  }

  @Override
  public JRow refreshRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, JRow row) {
    JDomainObject o = new JDomainObject(row.getOid());
    JSelectObject jslObject = o.select(ctx, JSelectObject.class);
    row.getColumnValues().put(BasicPolicyState.INSTANCE, new JInput(jslObject.getState().getLabel(ctx)));
    return row;
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectCompanyUnitsExpand.Connection connection) {
    SelectCompanyUnitsExpand unit = connection.getRelated();
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(unit.getTitle()));
    columnValues.put(BasicFullTitle.INSTANCE, () -> new JInput(unit.getFullTitle()));
    columnValues.put(BasicPolicyState.INSTANCE, () -> new JInput(unit.getState().getLabel(ctx)));

    return new JRow(unit.getId(), connection.getId(), unit.getCode(), unit.getTitle(), columnValues);
  }
}
