package ru.demo.jmp.td.schema.ui.form;

import ru.demo.jmp.commons.schema.select.SelectResponsiblePerson;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersons;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.demo.jmp.td.schema.attribute.AttrNumberOfSheets;
import ru.demo.jmp.td.schema.relationship.RelSetOfDocumentsResponsible;
import ru.demo.jmp.td.schema.select.SelectDocument.SelectProject;
import ru.demo.jmp.td.schema.select.SelectDocument.SelectSetOfDocuments;
import ru.demo.jmp.td.schema.type.TypeDocProject;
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
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormSetOfDocumentsView extends JForm {
  public final static FormSetOfDocumentsView INSTANCE = new FormSetOfDocumentsView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectSetOfDocuments jsl = new JDomainObject(requestParams.getRequiredOID()).select(ctx,
        SelectSetOfDocuments.class);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> {
          return new JInput(jsl.getCode());
        }));
    fields.put(BasicRelease.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.revision"))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> {
          return new JInput(jsl.getRelease());
        }));
    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> {
          return new JInput(jsl.getTitle());
        }));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea)
        .setValue((f) -> {
          return new JInput(jsl.getDescription());
        }));

    fields.put(RelSetOfDocumentsResponsible.INSTANCE, JField.builder()
        .setLabel(RelSetOfDocumentsResponsible.INSTANCE.getLabel(ctx))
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
        .setValue(jsl.getResponsibles(), SelectResponsiblePerson::getLogin, SelectResponsiblePerson::getDisplay));

    fields.put(TypeDocProject.INSTANCE, JField.builder()
        .setLabel(TypeDocProject.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JChoice)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setValue((f) -> {
          SelectProject project = jsl.getProject();
          return new JInput(project.getCode(), project.getCode(), project.getId());
        }));

    fields.put(AttrNumberOfSheets.INSTANCE, JField.builder()
        .setLabel(AttrNumberOfSheets.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setDescription("Количество листов рассчитывается автоматически при загрузке итогового pdf файла")
        .setValue((f) -> {
          return new JInput(String.valueOf(jsl.getNumberOfSheets()));
        }));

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

    fields.reConnect(ctx, RelSetOfDocumentsResponsible.INSTANCE, domainObject,
        RelSetOfDocumentsResponsible.INSTANCE, JDirection.FROM);

    domainObject.applyChanges(ctx);
  }
}
