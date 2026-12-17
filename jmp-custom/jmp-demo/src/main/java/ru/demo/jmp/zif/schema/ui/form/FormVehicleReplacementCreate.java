package ru.demo.jmp.zif.schema.ui.form;

import java.time.Instant;
import java.util.UUID;

import ru.demo.jmp.zif.schema.attribute.AttrTireInstall;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementFact;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementPlan;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementReason;
import ru.demo.jmp.zif.schema.relationship.RelTireBrand;
import ru.demo.jmp.zif.schema.ui.inquiry.InquiryTiresBrandAll;
import ru.demo.jmp.zif.schema.ui.table.TableTiresBrand;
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
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormVehicleReplacementCreate extends JForm {
  public final static FormVehicleReplacementCreate INSTANCE = new FormVehicleReplacementCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {

    JDomainObject object = new JDomainObject(requestBody.getRequestParams().getRequiredUUID("tireOID"));

    JFields fields = new JFields();

    fields.put("section1", JField.builder()
        .setLabel("Новая шина")
        .setRenderComponent(JField.R.JSectionH1));

    fields.put(AttrTireReplacementFact.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.ATRTireReplacementDate"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate));

    fields.put(RelTireBrand.INSTANCE, JField.builder()
        .setLabel(RelTireBrand.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TableTiresBrand.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryTiresBrandAll.INSTANCE,
            JHrefTable.RowSelection.SINGLE)));

    fields.put(AttrTireReplacementReason.INSTANCE, JField.builder()
        .setLabel(AttrTireReplacementReason.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextarea));

    fields.put(AttrTireReplacementPlan.INSTANCE, JField.builder()
        .setLabel(AttrTireReplacementPlan.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate));

    fields.put(JField.CURRENT_OID, JField.builder()
        .setHidden(true)
        .setValue((f) -> {
          return new JInput("", "", object.getId());
        }));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    // nothing
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    UUID currentOID = requestBody.getSubmitFields().getRequiredCurrentOID();
    JDomainObject object = new JDomainObject(currentOID);
    JDomainObject newObject = object.release(ctx);

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(AttrTireReplacementPlan.INSTANCE, input -> {
      newObject.changes().setAttributeValue(AttrTireReplacementPlan.INSTANCE, Instant.parse(input.getValue()));
    });

    fields.ifSingleInputChanged(AttrTireReplacementFact.INSTANCE, input -> {
      object.changes().setAttributeValue(AttrTireReplacementFact.INSTANCE, Instant.parse(input.getValue()));
      newObject.changes().setAttributeValue(AttrTireInstall.INSTANCE, Instant.parse(input.getValue()));
    });

    fields.ifSingleInputChanged(AttrTireReplacementReason.INSTANCE, input -> {
      object.changes().setAttributeValue(AttrTireReplacementReason.INSTANCE, input.getValue());
    });

    fields.reConnect(ctx, RelTireBrand.INSTANCE, newObject,
        RelTireBrand.INSTANCE, JDirection.FROM);

    newObject.applyAttributeValues(ctx);
    object.applyAttributeValues(ctx);

    return new JFormCreateRSDto(newObject);
  }
}