package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.Set;

import ru.demo.jmp.commons.schema.policy.PolicyCompany;
import ru.demo.jmp.commons.schema.select.SelectMySearch;
import ru.demo.jmp.commons.schema.type.TypeCompany;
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
public class InquiryActiveCompanies extends JInquiry {
  public final static InquiryActiveCompanies INSTANCE = new InquiryActiveCompanies();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch where = JSearch.builder()
        .and(BasicPolicyState.INSTANCE, JQ.EQ, PolicyCompany.StateActive.INSTANCE)
        .andSearchVector(requestParams.get(JRequestParams.SEARCH_TEXT))
        .build();

    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeCompany.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setWhere(where)
        .setMapper(SelectMySearch.class)
        .setLastReleaseOnly(true)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
