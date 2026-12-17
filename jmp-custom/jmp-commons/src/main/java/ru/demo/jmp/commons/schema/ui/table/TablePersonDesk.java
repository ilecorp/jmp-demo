package ru.demo.jmp.commons.schema.ui.table;

import java.util.ArrayList;
import java.util.List;

import ru.demo.jmp.commons.schema.select.SelectPersonFull;
import ru.demo.jmp.commons.schema.select.SelectPersonFull.SelectCompany;
import ru.demo.jmp.commons.schema.select.SelectPersonFull.SelectMember;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class TablePersonDesk extends JTable<SelectPersonFull> {
  public final static TablePersonDesk INSTANCE = new TablePersonDesk();

  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put("login", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.login"))
        .setRequired(true)
        .setColumnLeftFixed()
        .setRenderComponent(JField.RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP)));

    fields.put("lastName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.last-name"))
        .setRequired(true));

    fields.put("firstName", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.first-name"))
        .setRequired(true));

    fields.put("company", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.company"))
        .setEditable(false));

    /*
     * fields.put(ARSPersonDelegates.RELATIONSHIP, JField.builder()
     * .setLabel(ARSPersonDelegates.RELATIONSHIP.getLabel(ctx))
     * .setRenderComponent(JField.R.JChoice)
     * .setHref(new JHrefNavigator(JTarget.TOP))
     * .setRenderComponent(JField.RCell.JLink)
     * .setEditable(false));
     */

    fields.put("originated", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.originated"))
        .setEditable(false)
        .setRenderComponent(JField.R.JDatetime)
        .setColumnWidth(300));

    fields.put("state", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.state"))
        .setColumnRightFixed()
        .setEditable(false));

    return fields;
  }

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectPersonFull jslPerson) {
    JRowValues columnValues = new JRowValues();
    columnValues.put("login", () -> new JInput(jslPerson.getLogin()));
    columnValues.put("lastName", () -> new JInput(jslPerson.getLastName()));
    columnValues.put("firstName", () -> new JInput(jslPerson.getFirstName()));
    columnValues.put("company", () -> {
      List<SelectMember> members = jslPerson.getMembers();
      List<JValue> values = new ArrayList<>();
      for (SelectMember member : members) {
        SelectCompany company = member.getRelated();
        values.add(new JValue(company.getShortCode(), company.getTitle(), company.getId(), member.getId()));
      }

      return new JInput(values);
    });

    /*
     * columnValues.put(ARSPersonDelegates.RELATIONSHIP, () -> {
     * List<JSLPersonFull.JSLDelegate> members = jslPerson.getDelegates();
     * List<JValue> values = new ArrayList<>();
     * for (JSLPersonFull.JSLDelegate delegate : members) {
     * JSLPersonFull.JSLPerson personDelegate = delegate.getRelated();
     * values.add(new JValue(personDelegate.getLogin(), personDelegate.getTitle(),
     * personDelegate.getId(),
     * delegate.getId()));
     * }
     * 
     * return new JInput(values);
     * });
     */

    columnValues.put("originated", () -> new JInput(jslPerson.getOriginated().toString()));
    columnValues.put("state", () -> new JInput(jslPerson.getState().getLabel(ctx)));

    return new JRow(
        jslPerson.getId(),
        jslPerson.getLogin(),
        jslPerson.getTitle(),
        columnValues);
  }

}
