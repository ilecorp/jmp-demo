package ru.demo.jmp.commons.schema.ui.table;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.demo.jmp.commons.schema.select.SelectCompanyMembersExpand;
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
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;

@JModelPart
public class TableCompanyMembers extends JTable<SelectCompanyMembersExpand.Connection> {
  public final static TableCompanyMembers INSTANCE = new TableCompanyMembers();

  @Override
  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.login"))
        .setEditable(false)
        .setRenderComponent(JField.RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP)));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.full-name"))
        .setEditable(false));

    fields.put(AttrPersonRole.INSTANCE, JField.builder()
        .setLabel(AttrPersonRole.INSTANCE.getLabel(ctx))
        .setEditable(false));

    return fields;
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectCompanyMembersExpand.Connection connection) {
    SelectCompanyMembersExpand person = connection.getRelated();
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicCode.INSTANCE, () -> new JInput(person.getLogin()));
    columnValues.put(BasicFullTitle.INSTANCE, () -> new JInput(person.getFullName()));
    columnValues.put(AttrPersonRole.INSTANCE,
        () -> new JInput(roleLabel(ctx, connection.getRole())));

    return new JRow(connection.getRelated().getId(), connection.getId(),
        person.getLogin(), person.getFullName(), columnValues);
  }

  private String roleLabel(JContext ctx, String role) {
    if (role == null || role.isBlank() || !AttrPersonRole.INSTANCE.getChoices().contains(role)) {
      return role;
    }
    return ctx.getMessage(AttrPersonRole.INSTANCE.getClass().getName() + "." + role);
  }

  @Override
  public void removeRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, JRow row) {
    new JDomainConnection(row.getCid()).delete(ctx);
  }
}
