package ru.demo.jmp.commons.schema.ui.form;

import java.util.LinkedHashMap;
import java.util.List;

import org.springframework.util.StringUtils;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersonsSearch;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.exception.JBusinessError;
import ru.ilecorp.jmp.core.exception.JErrorMessages;

@JModelPart
public class FormCompanyMemberAdd extends JForm {
  public final static FormCompanyMemberAdd INSTANCE = new FormCompanyMemberAdd();
  public final static String PERSON_FIELD = "person";
  public final static String ROLE_FIELD = "role";

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(PERSON_FIELD, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.user"))
        .setEditable(true)
        .setRequired(true)
        .setShowClear(true)
        .setRenderComponent(JField.R.JSmartChoice)
        .putSetting(JRequestParams.INQUIRY, InquiryActivePersonsSearch.INSTANCE)
        .putSetting(JRequestParams.ROW_SELECTION, "SINGLE")
        .setHref(new JHrefNavigator(JTarget.TOP)));

    fields.put(ROLE_FIELD, JField.builder()
        .setLabel(AttrPersonRole.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JListbox)
        .setSelectOptions(new JField.Options(
            AttrPersonRole.INSTANCE.getDataTypeValue().getDisplayValue(),
            new LinkedHashMap<>()))
        .setSelectOptions(ctx, AttrPersonRole.INSTANCE));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = requestBody.getSubmitFields();
    List<JValue> personValues = fields.getRequired(PERSON_FIELD).getValue().getInput();
    List<JValue> roleValues = fields.getRequired(ROLE_FIELD).getValue().getInput();

    if (personValues.isEmpty() || personValues.getFirst().getOid() == null) {
      throw new JBusinessError(JErrorMessages.REQUIRED_PARAMETER_MISSING, PERSON_FIELD);
    }
    if (roleValues.isEmpty() || !StringUtils.hasText(roleValues.getFirst().getValue())) {
      throw new JBusinessError(JErrorMessages.REQUIRED_PARAMETER_MISSING, ROLE_FIELD);
    }

    JDomainConnection connection = new JDomainConnection();
    connection.changes().setAttributeValue(AttrPersonRole.INSTANCE, roleValues.getFirst().getValue());
    connection.create(ctx, RelMember.INSTANCE,
        requestParams.getRequiredOID(), personValues.getFirst().getOid());
  }
}
