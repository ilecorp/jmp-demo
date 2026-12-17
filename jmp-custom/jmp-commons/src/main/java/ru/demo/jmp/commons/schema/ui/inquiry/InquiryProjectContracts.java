package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.relationship.RelProjectContracts;
import ru.demo.jmp.commons.schema.select.SelectProjectContractsExpand;
import ru.demo.jmp.commons.schema.type.TypeContract;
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
public class InquiryProjectContracts extends JInquiry {
  public final static InquiryProjectContracts INSTANCE = new InquiryProjectContracts();

  @Override
  public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    List<SelectProjectContractsExpand.Connection> results = new JDomainObject(requestParams.getRequiredOID())
        .expand(ctx,
            Set.of(RelProjectContracts.INSTANCE),
            Set.of(TypeContract.INSTANCE),
            JDirection.TO,
            0,
            SelectProjectContractsExpand.Connection.class,
            null,
            null,
            0);

    return new JQueryResult(results);
  }
}
