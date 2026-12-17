package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.Set;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
import ru.demo.jmp.commons.schema.select.SelectPersonFull;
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
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;

@JModelPart
public class InquiryActivePersons extends JInquiry {
  public final static InquiryActivePersons INSTANCE = new InquiryActivePersons();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch.Builder builder = JSearch.builder()
        .and(BasicPolicyState.INSTANCE, JQ.EQ, PolicyPerson.StateActive.INSTANCE);

    requestParams.getOptionalParam(JRequestParams.SEARCH_TEXT)
        .ifPresent(builder::andSearchVector);

    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypePerson.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setWhere(builder.build())
        .setMapper(SelectPersonFull.class)
        .setLastReleaseOnly(true)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
