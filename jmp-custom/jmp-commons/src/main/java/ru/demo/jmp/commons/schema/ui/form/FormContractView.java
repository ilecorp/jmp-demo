package ru.demo.jmp.commons.schema.ui.form;

import java.time.Instant;

import ru.demo.jmp.commons.schema.attribute.AttrContractCost;
import ru.demo.jmp.commons.schema.attribute.AttrContractEndDate;
import ru.demo.jmp.commons.schema.attribute.AttrContractSigningDate;
import ru.demo.jmp.commons.schema.relationship.RelContractCustomer;
import ru.demo.jmp.commons.schema.relationship.RelContractExecutor;
import ru.demo.jmp.commons.schema.select.SelectContract;
import ru.demo.jmp.commons.schema.select.SelectContract.CompanyOID;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryAllCompany;
import ru.demo.jmp.commons.schema.ui.table.TableCompanyDesk;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormContractView extends JForm {
  public final static FormContractView INSTANCE = new FormContractView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectContract contract = new JDomainObject(requestParams.getRequiredOID()).select(ctx, SelectContract.class);
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(field -> new JInput(contract.getCode())));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(field -> new JInput(contract.getTitle())));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea)
        .setValue(field -> new JInput(contract.getDescription())));

    fields.put(AttrContractCost.INSTANCE, JField.builder()
        .setLabel(AttrContractCost.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .putSetting("type", "number")
        .putSetting("step", "0.01")
        .setValue(field -> new JInput(contract.getContractCost())));

    fields.put(AttrContractSigningDate.INSTANCE, JField.builder()
        .setLabel(AttrContractSigningDate.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setShowClear(true)
        .setRenderComponent(JField.R.JDate)
        .setValue(field -> new JInput(
            contract.getSigningDate() == null ? null : contract.getSigningDate().toString())));

    fields.put(AttrContractEndDate.INSTANCE, JField.builder()
        .setLabel(AttrContractEndDate.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setShowClear(true)
        .setRenderComponent(JField.R.JDate)
        .setValue(field -> new JInput(
            contract.getEndDate() == null ? null : contract.getEndDate().toString())));

    fields.put(RelContractCustomer.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.customer"))
        .setEditable(true)
        .setRequired(true)
        .setShowClear(true)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TableCompanyDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryAllCompany.INSTANCE,
            RowSelection.SINGLE))
        .setValue(contract.getCustomers(), CompanyOID::getShortCode, CompanyOID::getTitle));

    fields.put(RelContractExecutor.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.executor"))
        .setEditable(true)
        .setRequired(true)
        .setShowClear(true)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TableCompanyDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryAllCompany.INSTANCE,
            RowSelection.MULTI))
        .setValue(contract.getExecutors(), CompanyOID::getShortCode, CompanyOID::getTitle));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());
    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicCode.INSTANCE,
        input -> domainObject.changes().setCode(input.getValue()));
    fields.ifSingleInputChanged(BasicTitle.INSTANCE,
        input -> domainObject.changes().setTitle(input.getValue()));
    fields.ifSingleInputChanged(BasicDescription.INSTANCE,
        input -> domainObject.changes().setDescription(input.getValue()));
    fields.ifSingleInputChanged(AttrContractCost.INSTANCE,
        input -> domainObject.changes().setAttributeValue(AttrContractCost.INSTANCE,
            input.getValue() == null || input.getValue().isBlank() ? null : new JReal(input.getValue())));
    fields.ifSingleInputChanged(AttrContractSigningDate.INSTANCE,
        input -> domainObject.changes().setAttributeValue(AttrContractSigningDate.INSTANCE,
            input.getValue() == null || input.getValue().isBlank() ? null : Instant.parse(input.getValue())));
    fields.ifSingleInputChanged(AttrContractEndDate.INSTANCE,
        input -> domainObject.changes().setAttributeValue(AttrContractEndDate.INSTANCE,
            input.getValue() == null || input.getValue().isBlank() ? null : Instant.parse(input.getValue())));

    fields.reConnect(ctx, RelContractCustomer.INSTANCE, domainObject,
        RelContractCustomer.INSTANCE, JDirection.FROM);
    fields.reConnect(ctx, RelContractExecutor.INSTANCE, domainObject,
        RelContractExecutor.INSTANCE, JDirection.FROM);

    domainObject.applyChanges(ctx);
  }
}
