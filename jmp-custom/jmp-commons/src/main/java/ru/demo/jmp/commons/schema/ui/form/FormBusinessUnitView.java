package ru.demo.jmp.commons.schema.ui.form;

import ru.demo.jmp.commons.schema.select.SelectCompanyUnitsExpand;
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
public class FormBusinessUnitView extends JForm {
  public final static FormBusinessUnitView INSTANCE = new FormBusinessUnitView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectCompanyUnitsExpand unit = new JDomainObject(requestParams.getRequiredOID())
        .select(ctx, SelectCompanyUnitsExpand.class);
    JFields fields = new JFields();

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.short-title"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(field -> new JInput(unit.getTitle())));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.full-title"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(field -> new JInput(unit.getFullTitle())));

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
  }
}
