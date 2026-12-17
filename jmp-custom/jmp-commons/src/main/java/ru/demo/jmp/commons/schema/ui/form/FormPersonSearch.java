package ru.demo.jmp.commons.schema.ui.form;

import java.util.LinkedHashMap;
import java.util.Set;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActiveCompanies;
import ru.demo.jmp.commons.schema.ui.table.TableMySearchResults;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JField.Options;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JRelationshipIdSelect;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicModified;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormPersonSearch extends JForm {
  public final static FormPersonSearch INSTANCE = new FormPersonSearch();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.putRequiredSearch(ctx, requestParams, Set.of(TypePerson.INSTANCE), true, true);

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.login"))
        .setEditable(true)
        .setSearchTermBySelect(BasicCode.INSTANCE)
        .setRenderComponent(JField.RSearch.JTextbox));

    fields.put(RelMember.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.company"))
        .setEditable(true)
        .setRenderComponent(JField.RSearch.JChoice)
        .setSearchTermBySelect(new JRelationshipIdSelect(JDirection.FROM, RelMember.INSTANCE))
        .setChoice(new JHrefTable(
            TableMySearchResults.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActiveCompanies.INSTANCE,
            JHrefTable.RowSelection.MULTI)));

    fields.put(AttrLastName.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage(AttrLastName.INSTANCE.getLabel(ctx)))
        .setEditable(true)
        .setSearchTermBySelect(AttrLastName.INSTANCE)
        .setRenderComponent(JField.RSearch.JTextbox));

    /*
     * fields.put(Age.ATTRIBUTE, JField.builder()
     * .setLabel(ctx.getMessage("ru.common.jmp.label.age"))
     * .setEditable(true)
     * .setSearchTermBySelect(Age.ATTRIBUTE)
     * .setRenderComponent(JField.RSearch.JInteger));
     */

    fields.put(BasicPolicyState.INSTANCE, JField.builder()
        .setLabel(BasicPolicyState.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setSearchTermBySelect(BasicPolicyState.INSTANCE)
        .setSelectOptions(new Options(null, PolicyPerson.INSTANCE.getStates()
            .stream()
            .collect(LinkedHashMap::new,
                (map, state) -> map.put(state.getName(), state.getLabel(ctx)),
                LinkedHashMap::putAll)))
        .setRenderComponent(JField.RSearch.JListbox));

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
