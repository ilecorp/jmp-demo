package ru.demo.jmp.zif.schema.ui.form;

import java.util.concurrent.atomic.AtomicReference;

import ru.demo.jmp.zif.schema.policy.PolicyVehicle;
import ru.demo.jmp.zif.schema.relationship.RelBranchVehicle;
import ru.demo.jmp.zif.schema.select.SelectZifBranchMapping;
import ru.ilecorp.jmp.core.admin.IJTypeFormCreate;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.exception.JException;

@JModelPart
public class FormVehicleDynamicCreate extends JForm {
  public final static FormVehicleDynamicCreate INSTANCE = new FormVehicleDynamicCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject branchDO = new JDomainObject(requestBody.getRequestParams().getRequiredOID());
    SelectZifBranchMapping jsl = branchDO.select(ctx, SelectZifBranchMapping.class);

    if (jsl.getMapping() != null) {
      JType targetType = jsl.getMapping().getTargetJType();

      if (targetType instanceof IJTypeFormCreate typeFormCreate) {
        JFields fields = typeFormCreate.getFormCreate().resolveFields(ctx, requestParams, requestBody);

        // добавляем текущий oid навигатора в скрытое поле, которое затем отправиться
        // для создания связей
        fields.put(JField.CURRENT_OID, JField.builder()
            .setHidden(true)
            .setEditable(true)
            .setValue((f) -> {
              JRequestParams openerParams = requestBody.getRequestParams();
              return new JInput(openerParams.get(JRequestParams.VALUE), openerParams.get(JRequestParams.DISPLAY),
                  openerParams.getRequiredOID());
            }));

        fields.put("targetVehicle", JField.builder()
            .setHidden(true)
            .putSetting("type", targetType)
            .putSetting("form", typeFormCreate.getFormCreate()));

        return fields;

      }
    }

    throw new JException("Необходимо указать мэппинг ветки с классом ОМ");
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    requestBody.getSubmitFields().getOptional("targetVehicle").ifPresent(f -> {
      String formName = f.getSettings().get("form");
      JForm form = JModel.getRequiredAdminByName(formName);
      form.doSubmit(ctx, requestParams, requestBody);
    });

    requestBody.getSubmitFields().requiredConnectNewObjectAfterCreate(ctx, JField.CURRENT_OID, domainObject,
        RelBranchVehicle.INSTANCE,
        JDirection.TO);
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    AtomicReference<JType> typeRef = new AtomicReference<>();
    requestBody.getSubmitFields().getOptional("targetVehicle").ifPresent(f -> {
      String typeName = f.getSettings().get("type");
      typeRef.set(JModel.getRequiredAdminByName(typeName));
    });

    JDomainObject domainObject = new JDomainObject();

    domainObject.create(ctx, typeRef.get(), PolicyVehicle.INSTANCE);

    requestParams.put(JRequestParams.OID, domainObject.getId().toString());

    this.doSubmit(ctx, requestParams, requestBody);

    return new JFormCreateRSDto(domainObject);
  }
}
