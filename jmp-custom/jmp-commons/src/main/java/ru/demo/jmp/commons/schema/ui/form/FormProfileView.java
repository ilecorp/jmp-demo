package ru.demo.jmp.commons.schema.ui.form;

import ru.demo.jmp.commons.schema.select.SelectPerson;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;

@JModelPart
public class FormProfileView extends JForm {
  public final static FormProfileView INSTANCE = new FormProfileView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectPerson person = new JDomainObject(ctx.getId()).select(ctx, SelectPerson.class);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.login"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getLogin())));

    fields.put("lastName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.last-name"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getLastName())));

    fields.put("firstName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.first-name"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getFirstName())));

    fields.put("company", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.company"))
        .setEditable(true)
        .setEditable(false)
        .setValue((f) -> {
          SelectPerson.Company company = person.getCompany();
          return new JInput(company.getShortCode(), company.getId(), null);
        }));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(ctx.getId());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicCode.INSTANCE, (input) -> {
      domainObject.changes().setCode(input.getValue());
    });

    fields.ifSingleInputChanged("lastName", (input) -> {
      domainObject.changes().setAttributeValue(AttrLastName.INSTANCE,
          new JString(input.getValue()));
    });

    fields.ifSingleInputChanged("firstName", (input) -> {
      domainObject.changes().setAttributeValue(AttrFirstName.INSTANCE,
          new JString(input.getValue()));
    });

    domainObject.applyChanges(ctx);
  }
}
