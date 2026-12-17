package ru.demo.jmp.zif.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.select.SelectResponsiblePerson;
import ru.demo.jmp.zif.schema.relationship.RelVehicleResponsible;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectExpandBranchVehicleCategory extends JSelectObjectExpand<SelectExpandBranchVehicleCategory.Connection> {
  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicFullTitle.class)
  private String fullTitle;
  @JSelectBasic(BasicFullCode.class)
  private String fullCode;
  @JSelectBasic(BasicDescription.class)
  private String description;

  @JSelectToRelated(RelVehicleResponsible.class)
  private List<SelectResponsibleConnection> responsibleList;

  @JSelectBasic(BasicOriginated.class)
  private Instant originated;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Connection extends JSelectRelatedConnection<SelectExpandBranchVehicleCategory> {
    @JSelectBasic(BasicOriginated.class)
    private Instant originated;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectResponsibleConnection extends JSelectRelatedConnection<SelectResponsiblePerson> {
    @JSelectBasic(BasicOriginated.class)
    private Instant originated;
  }
}