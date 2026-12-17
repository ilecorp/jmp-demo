package ru.demo.jmp.commons.schema.ui.table;

import java.util.ArrayList;
import java.util.List;

import ru.demo.jmp.commons.schema.attribute.AttrContractCost;
import ru.demo.jmp.commons.schema.attribute.AttrContractEndDate;
import ru.demo.jmp.commons.schema.attribute.AttrContractSigningDate;
import ru.demo.jmp.commons.schema.relationship.RelContractCustomer;
import ru.demo.jmp.commons.schema.relationship.RelContractExecutor;
import ru.demo.jmp.commons.schema.select.SelectProjectContractsExpand;
import ru.demo.jmp.commons.schema.select.SelectProjectContractsExpand.CompanyOID;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JField.RCell;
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
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class TableProjectContracts extends JTable<SelectProjectContractsExpand.Connection> {
  public final static TableProjectContracts INSTANCE = new TableProjectContracts();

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

    fields.put(AttrContractCost.INSTANCE, JField.builder()
        .setLabel(AttrContractCost.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(AttrContractSigningDate.INSTANCE, JField.builder()
        .setLabel(AttrContractSigningDate.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JDate)
        .setEditable(false));

    fields.put(AttrContractEndDate.INSTANCE, JField.builder()
        .setLabel(AttrContractEndDate.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JDate)
        .setEditable(false));

    fields.put(RelContractCustomer.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.customer"))
        .setRenderComponent(RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setEditable(false));

    fields.put(RelContractExecutor.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.executor"))
        .setRenderComponent(RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setEditable(false));

    fields.put(BasicPolicyState.INSTANCE, JField.builder()
        .setLabel(BasicPolicyState.INSTANCE.getLabel(ctx))
        .setEditable(false));

    return fields;
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectProjectContractsExpand.Connection connection) {
    SelectProjectContractsExpand contract = connection.getRelated();
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicCode.INSTANCE, () -> new JInput(contract.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(contract.getTitle()));
    columnValues.put(AttrContractCost.INSTANCE, () -> new JInput(contract.getContractCost()));
    columnValues.put(AttrContractSigningDate.INSTANCE,
        () -> new JInput(contract.getSigningDate() == null ? null : contract.getSigningDate().toString()));
    columnValues.put(AttrContractEndDate.INSTANCE,
        () -> new JInput(contract.getEndDate() == null ? null : contract.getEndDate().toString()));
    columnValues.put(RelContractCustomer.INSTANCE,
        () -> companiesInput(contract.getCustomers()));
    columnValues.put(RelContractExecutor.INSTANCE,
        () -> companiesInput(contract.getExecutors()));
    columnValues.put(BasicPolicyState.INSTANCE, () -> new JInput(contract.getState().getLabel(ctx)));

    return new JRow(contract.getId(), connection.getId(), contract.getCode(), contract.getTitle(), columnValues);
  }

  private JInput companiesInput(List<? extends JSelectRelatedConnection<CompanyOID>> companies) {
    List<JValue> values = new ArrayList<>(companies.size());
    for (JSelectRelatedConnection<CompanyOID> company : companies) {
      CompanyOID related = company.getRelated();
      values.add(new JValue(related.getShortCode(), related.getTitle(), related.getId(), company.getId()));
    }
    return new JInput(values);
  }
}
