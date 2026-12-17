package ru.ilecorp.jmp.schema.ui.inquiry;

import java.util.Set;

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
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.schema.domain.DomainTstUi;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

@JModelPart
public final class InquiryTstUi extends JInquiry {
  public final static InquiryTstUi INSTANCE = new InquiryTstUi();

  public static JSearch buildWhere() {
    return JSearch.builder()
        .and(BasicCode.INSTANCE, JQ.GE, DomainTstUi.CODE_PREFIX)
        .and(BasicCode.INSTANCE, JQ.LT, DomainTstUi.CODE_PREFIX_UPPER_BOUND)
        .build();
  }

  @Override
  public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), true)
        .setByRequestMap(requestParams)
        .setWhere(buildWhere())
        .setMapper(getJSLByTable(requestParams))
        .setLastReleaseOnly(true)
        .build();

    return JDomainObject.query(ctx, objectQuery);
  }
}
