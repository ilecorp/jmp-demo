package ru.demo.jmp.supply.schema.ui.form;

import java.util.UUID;

import ru.demo.jmp.supply.schema.attribute.AttrAssertPosition;
import ru.demo.jmp.supply.schema.attribute.AttrManufacturer;
import ru.demo.jmp.supply.schema.attribute.AttrSAPCode;
import ru.demo.jmp.supply.schema.relationship.RelAssertBranchItem;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class FormAssetBranchNodeCreate extends JForm {
  public final static FormAssetBranchNodeCreate INSTANCE = new FormAssetBranchNodeCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setDescription("Оставьте пустым для генерации автокода")
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(AttrAssertPosition.INSTANCE, JField.builder()
        .setLabel(AttrAssertPosition.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(AttrManufacturer.INSTANCE, JField.builder()
        .setLabel(AttrManufacturer.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicFullCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.CodeOfManufacturer"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(AttrSAPCode.INSTANCE, JField.builder()
        .setLabel(AttrSAPCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.FullTitle"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea));

    // добавляем текущий oid навигатора в скрытое поле, которое затем отправиться
    // для создания связей
    fields.put(JField.CURRENT_OID, JField.builder()
        .setHidden(true)
        .setEditable(true)
        .setValue((f) -> {
          UUID openerOID = requestBody.getRequestParams().getRequiredOID();
          return new JInput(openerOID.toString(), openerOID.toString(), openerOID);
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

    fields.ifSingleInputChanged(AttrAssertPosition.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrAssertPosition.INSTANCE, input.getValue());
    });

    fields.ifSingleInputChanged(AttrManufacturer.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrManufacturer.INSTANCE, input.getValue());
    });

    fields.ifSingleInputChanged(BasicFullCode.INSTANCE, input -> {
      domainObject.changes().setFullCode(input.getValue());
    });

    fields.ifSingleInputChanged(AttrSAPCode.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrSAPCode.INSTANCE, input.getValue());
    });

    fields.ifSingleInputChanged(BasicFullTitle.INSTANCE, input -> {
      domainObject.changes().setFullTitle(input.getValue());
    });

    domainObject.applyChanges(ctx);
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFormCreateRSDto dto = super.create(ctx, requestParams, requestBody);

    requestBody.getSubmitFields().getOptional(JField.CURRENT_OID).ifPresent(input -> {
      JDomainConnection connection = new JDomainConnection();
      connection.create(ctx, RelAssertBranchItem.INSTANCE, input.getValue().getInput().get(0).getOid(),
          dto.getOid());

      dto.setCid(connection.getId());

    });

    return dto;
  }
}
