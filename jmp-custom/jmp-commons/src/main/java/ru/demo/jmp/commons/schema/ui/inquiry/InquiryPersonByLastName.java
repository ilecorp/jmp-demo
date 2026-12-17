package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.Set;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.select.SelectPerson;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JQ;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;

@JModelPart
public class InquiryPersonByLastName extends JInquiry {
  public final static InquiryPersonByLastName INSTANCE = new InquiryPersonByLastName();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch.Builder builder = JSearch.builder()
        .and(BasicPolicyState.INSTANCE, JQ.NEQ, PolicyPerson.StateArchive.INSTANCE);
    // .and(JLastName.ATTRIBUTE, JQ.IN, Set.of("qqqq", "Skvortsov"));

    requestParams.getOptionalParam("lastName").ifPresent(ln -> {
      builder.and(AttrLastName.INSTANCE, JQ.EQ, ln);
    });
    requestParams.getOptionalParam("firstName").ifPresent(ln -> {
      builder.and(AttrFirstName.INSTANCE, JQ.EQ, ln);
    });

    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypePerson.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setWhere(builder.build())
        .setMapper(SelectPerson.class)
        .setLastReleaseOnly(false)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
