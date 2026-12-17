package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.Set;

import ru.demo.jmp.commons.schema.policy.PolicyProject;
import ru.demo.jmp.commons.schema.type.TypeProject;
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
public class InquiryAllProjects extends JInquiry {
  public final static InquiryAllProjects INSTANCE = new InquiryAllProjects();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch where = JSearch.builder()
        .and(BasicPolicyState.INSTANCE, JQ.NEQ, PolicyProject.StateArchive.INSTANCE)
        .build();

    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeProject.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setMapper(getJSLByTable(requestParams))
        .setWhere(where)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
