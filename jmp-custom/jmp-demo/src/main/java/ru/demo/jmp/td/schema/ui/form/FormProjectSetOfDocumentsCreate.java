package ru.demo.jmp.td.schema.ui.form;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersons;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.demo.jmp.td.schema.relationship.RelProjectSet;
import ru.demo.jmp.td.schema.relationship.RelSetOfDocumentsResponsible;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.SelectObjectBasics;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormProjectSetOfDocumentsCreate extends JForm {
  public final static FormProjectSetOfDocumentsCreate INSTANCE = new FormProjectSetOfDocumentsCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JRequestParams openerParams = requestBody.getRequestParams();

    JDomainObject projectDO = new JDomainObject(openerParams.getRequiredOID());
    SelectObjectBasics basics = projectDO.selectBasics(ctx);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setDescription("Чертёж (-DR), смета (-SM) и спецификация (-SP) будут созданы автоматически.")
        .setValue((f) -> {
          return new JInput(basics.getCode() + "-");
        }));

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

    fields.put(RelSetOfDocumentsResponsible.INSTANCE, JField.builder()
        .setLabel(RelSetOfDocumentsResponsible.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JChoice)
        .setDescription("Пользователь, ответственный за сроки разработки комплекта.")
        .setChoice(new JHrefTable(
            TablePersonDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActivePersons.INSTANCE,
            JHrefTable.RowSelection.SINGLE)));

    // добавляем текущий oid навигатора в скрытое поле, которое затем отправиться
    // для создания связей
    fields.put(JField.CURRENT_OID, JField.builder()
        .setHidden(true)
        .setEditable(true)
        .setValue((f) -> {
          return new JInput(basics.getCode(), basics.getTitle(), projectDO.getId());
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

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    // TODO Auto-generated method stub
    JFormCreateRSDto dto = super.create(ctx, requestParams, requestBody);

    requestBody.getSubmitFields().getOptional(JField.CURRENT_OID).ifPresent(input -> {
      JDomainConnection connection = new JDomainConnection();
      connection.create(ctx, RelProjectSet.INSTANCE, input.getValue().getInput().get(0).getOid(),
          dto.getOid());

      dto.setCid(connection.getId());

    });

    return dto;
  }
}