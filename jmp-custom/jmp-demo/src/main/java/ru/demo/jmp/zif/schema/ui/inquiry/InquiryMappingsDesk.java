package ru.demo.jmp.zif.schema.ui.inquiry;

import java.util.Set;

import ru.demo.jmp.zif.schema.type.TypeZifClassMapping;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;

@JModelPart
public class InquiryMappingsDesk extends JInquiry {
  public final static InquiryMappingsDesk INSTANCE = new InquiryMappingsDesk();

  @Override
  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeZifClassMapping.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setMapper(getJSLByTable(requestParams))
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}