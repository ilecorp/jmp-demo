package ru.demo.jmp.supply.schema.ui.form;

import ru.demo.jmp.supply.schema.select.SelectAssertBranch;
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
public class FormAssetBranchView extends JForm {
  public final static FormAssetBranchView INSTANCE = new FormAssetBranchView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectAssertBranch jsl = new JDomainObject(requestParams.getRequiredOID()).select(ctx, SelectAssertBranch.class);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setDescription("SAP код")
        .setRenderComponent(JField.R.JTextbox)
        .setValue(f -> new JInput(jsl.getTitle())));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(f -> new JInput(jsl.getTitle())));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea)
        .setValue(f -> new JInput(jsl.getDescription())));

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
  }
}
