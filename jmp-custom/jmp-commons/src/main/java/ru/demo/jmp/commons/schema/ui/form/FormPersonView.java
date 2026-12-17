package ru.demo.jmp.commons.schema.ui.form;

import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.relationship.RelPersonDelegates;
import ru.demo.jmp.commons.schema.select.SelectPersonFull;
import ru.demo.jmp.commons.schema.select.SelectPersonFull.SelectCompany;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActiveCompanies;
import ru.demo.jmp.commons.schema.ui.table.TableMySearchResults;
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
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.attribute.AttrMiddleName;
import ru.ilecorp.jmp.core.schema.attribute.AttrPosition;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormPersonView extends JForm {
  public final static FormPersonView INSTANCE = new FormPersonView();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectPersonFull person = new JDomainObject(requestParams.getRequiredOID()).select(ctx, SelectPersonFull.class);

    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.login"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getLogin())));

    fields.put("lastName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.last-name"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getLastName())));

    fields.put("firstName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.first-name"))
        .setEditable(true)
        .setRequired(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getFirstName())));

    fields.put("middleName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.middle-name"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getMiddleName())));

    fields.put("company", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.company"))
        .setEditable(true)
        .setRenderComponent(JField.R.JChoice)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setChoice(new JHrefTable(
            TableMySearchResults.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActiveCompanies.INSTANCE,
            JHrefTable.RowSelection.SINGLE))
        .setValue(person.getMembers(), SelectCompany::getShortCode, SelectCompany::getTitle));

    /*
     * fields.put(ARSPersonDelegates.RELATIONSHIP, JField.builder()
     * .setLabel(ARSPersonDelegates.RELATIONSHIP.getLabel(ctx))
     * .setRenderComponent(JField.R.JChoice)
     * .setEditable(true)
     * .setShowClear(true)
     * .setHref(new JHrefNavigator(JTarget.TOP))
     * .setChoice(new JHrefTable(
     * ATBPersonDesk.TABLE,
     * JTarget.TOP,
     * JMNEmpty.TOOLBAR,
     * JMNTableChoiceActionBarDefault.ACTIONBAR,
     * AIQActivePersons.INQUIRY,
     * JHrefTable.RowSelection.MULTI))
     * .setValue((f) -> {
     * List<JSLDelegate> members = person.getDelegates();
     * List<JValue> values = new ArrayList<>();
     * for (JSLDelegate delegate : members) {
     * JSLPersonFull.JSLPerson personDelegate = delegate.getRelated();
     * values.add(new JValue(personDelegate.getLogin(),
     * personDelegate.getTitle(), personDelegate.getId(),
     * delegate.getId()));
     * }
     * 
     * return new JInput(values);
     * }));
     * 
     * fields.put("age", JField.builder()
     * .setLabel(ctx.getMessage("ru.common.jmp.label.age"))
     * .setEditable(true)
     * .setRenderComponent(JField.R.JTextbox)
     * .putSetting("type", "number")
     * .putSetting("step", "1")
     * .setValidation(new JSCall("useValidation", "jmxCheckIntegerInputType"))
     * .setValue((f) -> new JInput(String.valueOf(person.getAge())))
     * 
     * );
     */

    fields.put("position", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.position"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(person.getPosition())));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());

    JFields fields = requestBody.getSubmitFields();

    fields.ifSingleInputChanged(BasicCode.INSTANCE, input -> {
      domainObject.changes().setCode(input.getValue());
    });

    // для расчёта title и fullTitle меняем ФИО одновременно
    // т.е. вместо ifSingleInputChanged используем singleInputAction
    fields.singleInputAction("lastName", input -> {
      domainObject.changes().setAttributeValue(AttrLastName.INSTANCE, input.getValue());
    });
    fields.singleInputAction("firstName", input -> {
      domainObject.changes().setAttributeValue(AttrFirstName.INSTANCE,
          input.getValue());
    });
    fields.singleInputAction("middleName", input -> {
      domainObject.changes().setAttributeValue(AttrMiddleName.INSTANCE,
          input.getValue());
    });
    fields.singleInputAction("position", input -> {
      domainObject.changes().setAttributeValue(AttrPosition.INSTANCE,
          input.getValue());
    });

    /*
     * fields.ifSingleInputChanged("age", input -> {
     * domainObject.changes().setAttributeValue(Age.ATTRIBUTE,
     * Integer.parseInt(input.getValue()));
     * });
     */

    fields.reConnect(ctx, "company", domainObject, RelMember.INSTANCE, JDirection.TO);
    fields.reConnect(ctx, RelPersonDelegates.INSTANCE, domainObject, RelPersonDelegates.INSTANCE,
        JDirection.FROM);
    fields.reConnect(ctx, "smartDelegates", domainObject, RelPersonDelegates.INSTANCE,
        JDirection.FROM);
    domainObject.applyChanges(ctx);
  }
}
