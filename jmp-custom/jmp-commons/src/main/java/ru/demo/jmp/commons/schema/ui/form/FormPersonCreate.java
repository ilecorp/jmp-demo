package ru.demo.jmp.commons.schema.ui.form;

import org.springframework.util.StringUtils;

import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActiveCompanies;
import ru.demo.jmp.commons.schema.ui.table.TableMySearchResults;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.attribute.AttrMiddleName;
import ru.ilecorp.jmp.core.schema.attribute.AttrPosition;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormPersonCreate extends JForm {
  public final static FormPersonCreate INSTANCE = new FormPersonCreate();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.login"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox));

    fields.put("lastName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.last-name"))
        .setEditable(true)
        .setRequired(true)
        .setOnChange(new JSCall("useOnChange", "jmxComputePersonLFM"))
        .setRenderComponent(JField.R.JTextbox));

    fields.put("firstName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.first-name"))
        .setEditable(true)
        .setRequired(true)
        .setOnChange(new JSCall("useOnChange", "jmxComputePersonLFM"))
        .setRenderComponent(JField.R.JTextbox));

    fields.put("middleName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.middle-name"))
        .setEditable(true)
        .setRequired(false)
        .setOnChange(new JSCall("useOnChange", "jmxComputePersonLFM"))
        .setRenderComponent(JField.R.JTextbox));

    fields.put("lfm", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.full-name"))
        .setEditable(false)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put("company", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.company"))
        .setEditable(true)
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TableMySearchResults.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActiveCompanies.INSTANCE,
            JHrefTable.RowSelection.SINGLE)));

    /*
     * fields.put("age", JField.builder()
     * .setLabel(ctx.getMessage("ru.common.jmp.label.age"))
     * .setEditable(true)
     * .setRequired(true)
     * .setValidation(new JSCall("useValidation", "jmxCheckIntegerInputType"))
     * .setRenderComponent(JField.R.JTextbox));
     */

    fields.put("position", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.position"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    // nothing
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JType type = JModel.getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.TYPE));
    JPolicy policy = JModel
        .getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.POLICY));

    JDomainObject domainObject = new JDomainObject();
    requestBody.getSubmitFields().ifSingleInputChanged(BasicCode.INSTANCE, (input) -> {
      if (StringUtils.hasText(input.getValue()))
        domainObject.changes().setCode(input.getValue());
    });

    requestBody.getSubmitFields().ifSingleInputChanged("lastName", input -> {
      domainObject.changes().setAttributeValue(AttrLastName.INSTANCE,
          new JString(input.getValue()));
    });

    requestBody.getSubmitFields().ifSingleInputChanged("firstName", input -> {
      domainObject.changes().setAttributeValue(AttrFirstName.INSTANCE,
          new JString(input.getValue()));
    });

    requestBody.getSubmitFields().ifSingleInputChanged("middleName", input -> {
      domainObject.changes().setAttributeValue(AttrMiddleName.INSTANCE,
          input.getValue());
    });

    requestBody.getSubmitFields().ifSingleInputChanged("position", input -> {
      domainObject.changes().setAttributeValue(AttrPosition.INSTANCE,
          input.getValue());
    });

    /*
     * requestBody.getSubmitFields().ifSingleInputChanged("age", input -> {
     * domainObject.changes().setAttributeValue(Age.ATTRIBUTE,
     * new JInteger(Integer.parseInt(input.getValue())));
     * });
     */

    domainObject.create(ctx, type, policy);

    requestBody.getSubmitFields().reConnect(ctx, "company", domainObject, RelMember.INSTANCE, JDirection.TO);

    return new JFormCreateRSDto(domainObject);
  }
}
