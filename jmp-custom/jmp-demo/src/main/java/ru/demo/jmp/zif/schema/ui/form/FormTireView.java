package ru.demo.jmp.zif.schema.ui.form;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

import ru.demo.jmp.zif.schema.attribute.AttrTireAcceptablePressure;
import ru.demo.jmp.zif.schema.attribute.AttrTireInstall;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementPlan;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementReason;
import ru.demo.jmp.zif.schema.relationship.RelTireBrand;
import ru.demo.jmp.zif.schema.select.SelectExpandVehicleTires;
import ru.demo.jmp.zif.schema.ui.inquiry.InquiryTiresBrandAll;
import ru.demo.jmp.zif.schema.ui.table.TableTiresBrand;
import ru.demo.jmp.zif.utils.ZifOMClient;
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
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormTireView extends JForm {
  public final static FormTireView INSTANCE = new FormTireView();

  private static Map<String, UUID> PRIMITIVE_MAP = Map.of(
      "FL", UUID.fromString("212711b0-0910-11ef-a67e-65961f580c7e"),
      "FR", UUID.fromString("48dfd4d0-0910-11ef-a67e-65961f580c7e"),
      "RL", UUID.fromString("85e84320-0911-11ef-a67e-65961f580c7e"),
      "RR", UUID.fromString("e526bd30-0911-11ef-a67e-65961f580c7e"));

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredUUID("tireOID"));

    String tireLocation = requestParams.get("tireLocation");
    UUID targetPrimitiveId = PRIMITIVE_MAP.get(tireLocation);

    ZifOMClient zifOMClient = ctx.services().getBean(ZifOMClient.class);

    SelectExpandVehicleTires tire = domainObject.select(ctx, SelectExpandVehicleTires.class);

    JFields fields = new JFields();

    fields.put(AttrTireInstall.INSTANCE, JField.builder()
        .setLabel(AttrTireInstall.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate)
        .setValue((f) -> new JInput(tire.getInstall().toString())));

    fields.put(RelTireBrand.INSTANCE, JField.builder()
        .setLabel(RelTireBrand.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JChoice)
        // .setHref(new JHrefNavigator(JTarget.TOP))
        .setChoice(new JHrefTable(
            TableTiresBrand.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryTiresBrandAll.INSTANCE,
            JHrefTable.RowSelection.SINGLE))
        .setValue((f) -> {
          if (tire.getTireBrand() != null && tire.getTireBrand().size() > 0) {
            SelectExpandVehicleTires.ConnectionBrand brand = tire.getTireBrand().get(0);

            return new JInput(brand.getRelated().getTitle(),
                brand.getRelated().getId(), brand.getId());
          } else {
            return new JInput();
          }
        }));

    fields.put(AttrTireAcceptablePressure.INSTANCE, JField.builder()
        .setLabel(AttrTireAcceptablePressure.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setDescription("Автоматически отображается из справочника")
        .setValue((f) -> {
          if (tire.getTireBrand() != null && tire.getTireBrand().size() > 0) {
            SelectExpandVehicleTires.ConnectionBrand brand = tire.getTireBrand().get(0);

            return new JInput(brand.getRelated().getPressure().getDisplayValue());
          } else {
            return new JInput();
          }
        }));

    // TODO: перенести getObjectPropertyValue на фронт, асинхронно
    // здесь так лучше не делать, но для demo показа сойдёт
    fields.put("currentPressure", JField.builder()
        .setLabel(ctx.getMessage("ru.zifdemo.Label.CurrentPressure"))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setDescription("Отображается онлайн из ZIIOT https://***/")
        .setValue(
            f -> new JInput(zifOMClient.getObjectPropertyValue(requestParams.getRequiredOID(), targetPrimitiveId))));

    /*
     * fields.put(ATRTireReplacementReason.ATTRIBUTE, JField.builder()
     * .setLabel(ATRTireReplacementReason.ATTRIBUTE.getLabel(ctx))
     * .setEditable(true)
     * .setRequired(false)
     * .setRenderComponent(JField.R.JTextarea)
     * .setValue((f) -> new JInput(tire.getReplacementReason())));
     */

    fields.put(AttrTireReplacementPlan.INSTANCE, JField.builder()
        .setLabel(AttrTireReplacementPlan.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JDate)
        .setValue((f) -> new JInput(tire.getReplacementPlan().toString())));

    // добавляем текущий oid навигатора в скрытое поле, которое затем отправиться
    // для создания связей
    fields.put(JField.CURRENT_OID, JField.builder()
        .setHidden(true)
        .setEditable(true)
        .setValue((f) -> new JInput(tire.getCode(), tire.getCode(), tire.getId())));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = requestBody.getSubmitFields();
    JField currentOid = fields.getOptional(JField.CURRENT_OID).get();

    JDomainObject domainObject = new JDomainObject(currentOid.getValue().getInput().get(0).getOid());

    fields.ifSingleInputChanged(AttrTireInstall.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrTireInstall.INSTANCE, Instant.parse(input.getValue()));
    });

    fields.ifSingleInputChanged(AttrTireReplacementPlan.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrTireReplacementPlan.INSTANCE, Instant.parse(input.getValue()));
    });

    fields.ifSingleInputChanged(AttrTireReplacementReason.INSTANCE, input -> {
      domainObject.changes().setAttributeValue(AttrTireReplacementReason.INSTANCE, input.getValue());
    });

    requestBody.getSubmitFields().reConnect(ctx, RelTireBrand.INSTANCE, domainObject,
        RelTireBrand.INSTANCE, JDirection.FROM);

    domainObject.applyChanges(ctx);
  }
}