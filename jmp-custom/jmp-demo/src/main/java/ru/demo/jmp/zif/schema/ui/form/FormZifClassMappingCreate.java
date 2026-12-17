package ru.demo.jmp.zif.schema.ui.form;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicID;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;

@JModelPart
public class FormZifClassMappingCreate extends JForm {
  public final static FormZifClassMappingCreate INSTANCE = new FormZifClassMappingCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicID.INSTANCE, JField.builder()
        .setLabel(BasicID.INSTANCE.getLabel(ctx))
        .setDescription("Идентификатор класса ZIIOT")
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicType.INSTANCE, JField.builder()
        .setLabel(BasicType.INSTANCE.getLabel(ctx))
        .setDescription("Полное имя типа, который будет создан в соответствии с классом ZIIOT")
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicType.INSTANCE, input -> {
      // проверяем что такой тип существует
      JType type = JModel.getRequiredAdminByName(input.getValue());
      domainObject.changes().setCode(type.getName());
    });

    fields.ifSingleInputChanged(BasicTitle.INSTANCE, input -> {
      domainObject.changes().setTitle(input.getValue());
    });

    domainObject.applyChanges(ctx);
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JType type = JModel.getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.TYPE));
    JPolicy policy = JModel
        .getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.POLICY));

    AtomicReference<JDomainObject> domainRef = new AtomicReference<>(new JDomainObject());
    requestBody.getSubmitFields().ifSingleInputChanged(BasicID.INSTANCE, (input) -> {
      domainRef.set(new JDomainObject(UUID.fromString(input.getValue())));
    });

    domainRef.get().create(ctx, type, policy);

    requestParams.put(JRequestParams.OID, domainRef.get().getId().toString());

    doSubmit(ctx, requestParams, requestBody);

    return new JFormCreateRSDto(domainRef.get());
  }
}
