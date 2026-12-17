package ru.demo.jmp.supply.schema.ui.form;

import ru.demo.jmp.supply.schema.attribute.AttrAssertPosition;
import ru.demo.jmp.supply.schema.attribute.AttrManufacturer;
import ru.demo.jmp.supply.schema.attribute.AttrSAPCode;
import ru.demo.jmp.supply.schema.select.SelectAssemblyPart;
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
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@JModelPart
public class FormAssetNodeView extends JForm {
  public final static FormAssetNodeView INSTANCE = new FormAssetNodeView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectAssemblyPart jsl = new JDomainObject(requestParams.getRequiredOID()).select(ctx,
        SelectAssemblyPart.class);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getCode())));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getTitle())));

    fields.put(AttrAssertPosition.INSTANCE, JField.builder()
        .setLabel(AttrAssertPosition.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getPosition())));

    fields.put(AttrManufacturer.INSTANCE, JField.builder()
        .setLabel(AttrManufacturer.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getManufacturer())));

    fields.put(BasicFullCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.CodeOfManufacturer"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getCodeOfManufacturer())));

    fields.put(AttrSAPCode.INSTANCE, JField.builder()
        .setLabel(AttrSAPCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(jsl.getSapCode())));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.FullTitle"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextarea)
        .setValue((f) -> new JInput(jsl.getFullTitle())));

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
}