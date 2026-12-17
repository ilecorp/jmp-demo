package ru.demo.jmp.td.schema.ui.form;

import java.time.Instant;

import ru.demo.jmp.commons.schema.select.SelectResponsiblePerson;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersons;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.demo.jmp.td.schema.attribute.AttrProjectPlanEnd;
import ru.demo.jmp.td.schema.relationship.RelProjectResponsible;
import ru.demo.jmp.td.schema.select.SelectProject;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JInput;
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
public class FormDocProjectView extends JForm {
  public final static FormDocProjectView INSTANCE = new FormDocProjectView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectProject project = new JDomainObject(requestParams.getRequiredOID()).select(ctx, SelectProject.class);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> {
          return new JInput(project.getCode());
        }));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> {
          return new JInput(project.getTitle());
        }));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea)
        .setValue((f) -> {
          return new JInput(project.getDescription());
        }));

    fields.put(RelProjectResponsible.INSTANCE, JField.builder()
        .setLabel(RelProjectResponsible.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JChoice)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setChoice(new JHrefTable(
            TablePersonDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActivePersons.INSTANCE,
            JHrefTable.RowSelection.SINGLE))
        .setValue(project.getResponsible(), SelectResponsiblePerson::getLogin, SelectResponsiblePerson::getDisplay));

    fields.put(AttrProjectPlanEnd.INSTANCE, JField.builder()
        .setLabel(AttrProjectPlanEnd.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate)
        .setValue((f) -> {
          return new JInput(project.getPlanEnd().toString());
        }));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicCode.INSTANCE, input -> {
      domainObject.changes().setCode(input.getValue());
    });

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
