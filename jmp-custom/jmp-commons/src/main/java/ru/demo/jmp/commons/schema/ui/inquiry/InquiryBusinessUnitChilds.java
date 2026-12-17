package ru.demo.jmp.commons.schema.ui.inquiry;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.relationship.RelCompanyUnits;
import ru.demo.jmp.commons.schema.select.SelectCompanyUnitsExpand;
import ru.demo.jmp.commons.schema.type.TypeBusinessUnit;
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
public class InquiryBusinessUnitChilds extends JInquiry {
  public final static InquiryBusinessUnitChilds INSTANCE = new InquiryBusinessUnitChilds();

  @Override
  public IJQueryResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject companyDO = new JDomainObject(requestParams.getRequiredOID());

    List<SelectCompanyUnitsExpand.Connection> results = companyDO.expand(ctx, Set.of(RelCompanyUnits.INSTANCE),
        Set.of(TypeBusinessUnit.INSTANCE),
        JDirection.TO, 0, SelectCompanyUnitsExpand.Connection.class,
        null, null,
        0);

    return new JQueryResult(results);
  }
}