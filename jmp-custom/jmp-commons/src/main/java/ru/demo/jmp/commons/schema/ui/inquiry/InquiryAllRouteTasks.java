package ru.demo.jmp.commons.schema.ui.inquiry;

import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;

@JModelPart
public class InquiryAllRouteTasks extends JInquiry {
  public final static InquiryAllRouteTasks INSTANCE = new InquiryAllRouteTasks();

  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    return JDomainObject.query(ctx, null);
  }
}
