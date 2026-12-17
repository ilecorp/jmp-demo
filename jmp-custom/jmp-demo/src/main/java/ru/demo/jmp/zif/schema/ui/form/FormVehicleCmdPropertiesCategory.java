package ru.demo.jmp.zif.schema.ui.form;

import ru.demo.jmp.commons.schema.select.SelectResponsiblePerson;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersonsSearch;
import ru.demo.jmp.zif.schema.relationship.RelVehicleResponsible;
import ru.demo.jmp.zif.schema.select.SelectExpandBranchVehicleCategory;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class FormVehicleCmdPropertiesCategory extends JForm {
  public final static FormVehicleCmdPropertiesCategory INSTANCE = new FormVehicleCmdPropertiesCategory();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectExpandBranchVehicleCategory jsl = new JDomainObject(requestParams.getRequiredOID()).select(ctx,
        SelectExpandBranchVehicleCategory.class);

    JFields fields = new JFields();

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getTitle())));

    fields.put(BasicFullCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.VIN"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getFullCode())));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.RegNumber"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox).setValue((f) -> new JInput(jsl.getFullTitle())));

    fields.put(RelVehicleResponsible.INSTANCE, JField.builder()
        .setLabel(RelVehicleResponsible.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRenderComponent(JField.R.JSmartChoice)
        .putSetting(JRequestParams.INQUIRY, InquiryActivePersonsSearch.INSTANCE)
        .putSetting(JRequestParams.ROW_SELECTION, RowSelection.SINGLE.name())
        .setShowClear(true)
        .setValue(jsl.getResponsibleList(), SelectResponsiblePerson::getLogin, SelectResponsiblePerson::getTitle));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicTitle.INSTANCE, input -> {
      domainObject.changes().setTitle(input.getValue());
    });

    fields.ifSingleInputChanged(BasicFullCode.INSTANCE, input -> {
      domainObject.changes().setFullCode(input.getValue());
    });

    fields.ifSingleInputChanged(BasicFullTitle.INSTANCE, input -> {
      domainObject.changes().setFullTitle(input.getValue());
    });

    requestBody.getSubmitFields().reConnect(ctx, RelVehicleResponsible.INSTANCE, domainObject,
        RelVehicleResponsible.INSTANCE, JDirection.FROM);

    domainObject.applyChanges(ctx);
  }
}
