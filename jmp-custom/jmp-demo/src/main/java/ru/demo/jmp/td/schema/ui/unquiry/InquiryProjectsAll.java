package ru.demo.jmp.td.schema.ui.unquiry;

import java.util.Set;

import ru.demo.jmp.td.schema.type.TypeDocProject;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;

@JModelPart
public class InquiryProjectsAll extends JInquiry {
  public final static InquiryProjectsAll INSTANCE = new InquiryProjectsAll();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeDocProject.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setMapper(getJSLByTable(requestParams))
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
