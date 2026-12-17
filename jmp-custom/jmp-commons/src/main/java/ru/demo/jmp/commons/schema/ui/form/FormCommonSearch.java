package ru.demo.jmp.commons.schema.ui.form;

import java.util.Set;

import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicModified;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;

@JModelPart
public class FormCommonSearch extends JForm {
  public final static FormCommonSearch INSTANCE = new FormCommonSearch();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.putRequiredSearch(ctx, requestParams, Set.of(), true, true);

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setSearchTermBySelect(BasicCode.INSTANCE)
        .putSetting(JSettings.OPERATORS, "IN,NIN")
        .setRenderComponent(JField.RSearch.JTextbox));

    fields.put(BasicOriginated.INSTANCE, JField.builder()
        .setLabel(BasicOriginated.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setSearchTermBySelect(BasicOriginated.INSTANCE)
        .setRenderComponent(JField.RSearch.JDatetime));

    fields.put(BasicModified.INSTANCE, JField.builder()
        .setLabel(BasicModified.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setSearchTermBySelect(BasicModified.INSTANCE)
        .setRenderComponent(JField.RSearch.JDatetime));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    // nothing
  }
}
