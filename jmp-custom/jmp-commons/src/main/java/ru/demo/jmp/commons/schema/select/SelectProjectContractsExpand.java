package ru.demo.jmp.commons.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.attribute.AttrContractCost;
import ru.demo.jmp.commons.schema.attribute.AttrContractEndDate;
import ru.demo.jmp.commons.schema.attribute.AttrContractSigningDate;
import ru.demo.jmp.commons.schema.relationship.RelContractCustomer;
import ru.demo.jmp.commons.schema.relationship.RelContractExecutor;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectProjectContractsExpand extends JSelectObjectExpand<SelectProjectContractsExpand.Connection> {
  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectAttribute(AttrContractCost.class)
  private Double contractCost;

  @JSelectAttribute(AttrContractSigningDate.class)
  private Instant signingDate;

  @JSelectAttribute(AttrContractEndDate.class)
  private Instant endDate;

  @JSelectToRelated(RelContractCustomer.class)
  private List<CustomerConnection> customers;

  @JSelectToRelated(RelContractExecutor.class)
  private List<ExecutorConnection> executors;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class CompanyOID extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String shortCode;

    @JSelectBasic(BasicTitle.class)
    private String title;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class CustomerConnection extends JSelectRelatedConnection<CompanyOID> {
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class ExecutorConnection extends JSelectRelatedConnection<CompanyOID> {
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Connection extends JSelectRelatedConnection<SelectProjectContractsExpand> {
  }
}
