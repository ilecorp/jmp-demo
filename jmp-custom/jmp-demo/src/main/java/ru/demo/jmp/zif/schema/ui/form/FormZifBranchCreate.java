package ru.demo.jmp.zif.schema.ui.form;

import ru.demo.jmp.zif.schema.relationship.RelBranchChild;
import ru.demo.jmp.zif.schema.relationship.RelClassMapping;
import ru.demo.jmp.zif.schema.ui.command.CmdZifReferenceMapping;
import ru.demo.jmp.zif.schema.ui.inquiry.InquiryMappingsDesk;
import ru.demo.jmp.zif.schema.ui.table.TableZifClassMapping;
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
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormZifBranchCreate extends JForm {
  public final static FormZifBranchCreate INSTANCE = new FormZifBranchCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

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

    fields.put(RelClassMapping.INSTANCE, JField.builder()
        .setLabel(CmdZifReferenceMapping.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JChoice)
        .setEditable(true)
        .setRequired(false)
        .setShowClear(true)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setChoice(new JHrefTable(
            TableZifClassMapping.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryMappingsDesk.INSTANCE,
            JHrefTable.RowSelection.SINGLE)));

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

    fields.ifSingleInputChanged(BasicTitle.INSTANCE, input -> {
      domainObject.changes().setTitle(input.getValue());
    });

    fields.ifSingleInputChanged(BasicDescription.INSTANCE, input -> {
      domainObject.changes().setDescription(input.getValue());
    });

    domainObject.applyChanges(ctx);

    requestBody.getSubmitFields().requiredConnectNewObjectAfterCreate(ctx, JField.CURRENT_OID, domainObject,
        RelBranchChild.INSTANCE,
        JDirection.TO);

    requestBody.getSubmitFields().reConnect(ctx, RelClassMapping.INSTANCE, domainObject,
        RelClassMapping.INSTANCE, JDirection.FROM);

  }
}
