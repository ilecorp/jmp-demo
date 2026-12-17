package ru.demo.jmp.supply.schema.ui.form;

import ru.demo.jmp.supply.schema.relationship.RelAssertBranch;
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
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class FormAssetBranchCreate extends JForm {
  public final static FormAssetBranchCreate INSTANCE = new FormAssetBranchCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setDescription("SAP код")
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

    domainObject.applyChanges(ctx);

    requestBody.getSubmitFields().requiredConnectNewObjectAfterCreate(ctx, JField.CURRENT_OID, domainObject,
        RelAssertBranch.INSTANCE,
        JDirection.TO);

  }
}
