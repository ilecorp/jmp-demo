package ru.demo.jmp.commons.schema.ui.form;

import ru.demo.jmp.commons.schema.relationship.RelCompanyUnits;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class FormCompanyUnitCreate extends JForm {
  public final static FormCompanyUnitCreate INSTANCE = new FormCompanyUnitCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.short-title"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.full-title"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put("currentCompany", JField.builder()
        .setHidden(true)
        .setEditable(true)
        .setValue(f -> {
          JRequestParams openerParams = requestBody.getRequestParams();
          return new JInput(openerParams.get(JRequestParams.VALUE), openerParams.get(JRequestParams.DISPLAY),
              openerParams.getRequiredOID());
        }));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());
    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicTitle.INSTANCE,
        input -> domainObject.changes().setTitle(input.getValue()));
    fields.ifSingleInputChanged(BasicFullTitle.INSTANCE,
        input -> domainObject.changes().setFullTitle(input.getValue()));

    domainObject.applyChanges(ctx);
    fields.requiredConnectNewObjectAfterCreate(ctx, "currentCompany", domainObject,
        RelCompanyUnits.INSTANCE, JDirection.TO);
  }
}
