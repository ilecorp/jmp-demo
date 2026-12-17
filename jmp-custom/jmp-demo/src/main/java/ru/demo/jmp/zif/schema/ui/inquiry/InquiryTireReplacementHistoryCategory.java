package ru.demo.jmp.zif.schema.ui.inquiry;

import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryResult;

@JModelPart
public class InquiryTireReplacementHistoryCategory extends JInquiry {
  public final static InquiryTireReplacementHistoryCategory INSTANCE = new InquiryTireReplacementHistoryCategory();

  @Override
  public JQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredUUID("tireOID"));

    return new JQueryResult(domainObject.selectReleases(ctx, getJSLByTable(requestParams)));
  }
}