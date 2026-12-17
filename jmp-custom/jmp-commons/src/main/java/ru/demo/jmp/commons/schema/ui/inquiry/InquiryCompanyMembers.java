package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.select.SelectCompanyMembersExpand;
import ru.demo.jmp.commons.schema.type.TypePerson;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.IJQueryResult;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryResult;

@JModelPart
public class InquiryCompanyMembers extends JInquiry {
  public final static InquiryCompanyMembers INSTANCE = new InquiryCompanyMembers();

  @Override
  public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject company = new JDomainObject(requestParams.getRequiredOID());

    List<SelectCompanyMembersExpand.Connection> results = company.expand(ctx,
        Set.of(RelMember.INSTANCE),
        Set.of(TypePerson.INSTANCE),
        JDirection.TO,
        0,
        SelectCompanyMembersExpand.Connection.class,
        null,
        null,
        0);

    return new JQueryResult(results);
  }
}
