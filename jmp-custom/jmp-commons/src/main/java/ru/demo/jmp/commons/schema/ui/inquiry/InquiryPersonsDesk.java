package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.Set;
import java.util.UUID;

import ru.demo.jmp.commons.schema.policy.PolicyPerson;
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
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicOwner;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;

@JModelPart
public class InquiryPersonsDesk extends JInquiry {
  public final static InquiryPersonsDesk INSTANCE = new InquiryPersonsDesk();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch where = JSearch.builder()
        .and(BasicPolicyState.INSTANCE, JQ.NEQ, PolicyPerson.StateArchive.INSTANCE)
        .and(BasicOwner.INSTANCE, JQ.NEQ, UUID.fromString("df9bd380-ff05-454b-84a1-e5da96159fb8"))
        .andNotIn(BasicCode.INSTANCE, Set.of("qqq", "skvortsovae"))
        .andNotIn(AttrLastName.INSTANCE, Set.of("Скворцов", "skvortsovae"))
        .build();

    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypePerson.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setWhere(where)
        .setMapper(getJSLByTable(requestParams))
        .setLastReleaseOnly(true)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
