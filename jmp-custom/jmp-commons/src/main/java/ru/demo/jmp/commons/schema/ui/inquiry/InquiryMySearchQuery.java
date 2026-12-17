package ru.demo.jmp.commons.schema.ui.inquiry;

import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.domain.JSearch;

@JModelPart
public class InquiryMySearchQuery extends JInquiry {
  public final static InquiryMySearchQuery INSTANCE = new InquiryMySearchQuery();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JSearch.Builder builder = JSearch.builder();

    requestParams.getOptionalParam(JRequestParams.SEARCH_TEXT)
        .ifPresent(builder::andSearchVector);

    JQueryObject objectQuery = JQueryObject.builder(JModel.getAllTypes(), true)
        .setByRequestMap(requestParams)
        .setWhere(builder.build())
        .setMapper(getJSLByTable(requestParams))
        .setLastReleaseOnly(false)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
