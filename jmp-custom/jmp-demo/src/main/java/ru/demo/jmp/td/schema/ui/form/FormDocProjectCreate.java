package ru.demo.jmp.td.schema.ui.form;

import java.time.Instant;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersons;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.demo.jmp.td.schema.attribute.AttrProjectPlanEnd;
import ru.demo.jmp.td.schema.relationship.RelProjectResponsible;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormDocProjectCreate extends JForm {
  public final static FormDocProjectCreate INSTANCE = new FormDocProjectCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setDescription("Укажите код или оставьте пустым - он будет сгенерирован автоматически")
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea));

    fields.put(RelProjectResponsible.INSTANCE, JField.builder()
        .setLabel(RelProjectResponsible.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TablePersonDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActivePersons.INSTANCE,
            JHrefTable.RowSelection.SINGLE)));

    fields.put(AttrProjectPlanEnd.INSTANCE, JField.builder()
        .setLabel(AttrProjectPlanEnd.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicTitle.INSTANCE, input -> {
      domainObject.changes().setTitle(input.getValue());
    });

    fields.ifSingleInputChanged(BasicDescription.INSTANCE, input -> {
      domainObject.changes().setDescription(input.getValue());
    });

    fields.ifSingleInputChanged(AttrProjectPlanEnd.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrProjectPlanEnd.INSTANCE, Instant.parse(input.getValue()));
    });

    fields.reConnect(ctx, RelProjectResponsible.INSTANCE, domainObject,
        RelProjectResponsible.INSTANCE, JDirection.FROM);

    domainObject.applyChanges(ctx);
  }
}
