package ru.demo.jmp.td.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.select.SelectResponsiblePerson;
import ru.demo.jmp.td.schema.relationship.RelSetOfDocumentsResponsible;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicReleaseIsLast;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectProjectChildSetsExpand extends JSelectObjectExpand<SelectProjectChildSetsExpand.Connection> {
  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicRelease.class)
  private String release;

  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicReleaseIsLast.class)
  private boolean releaseLast;
  @JSelectBasic(BasicDescription.class)
  private String description;

  @JSelectBasic(BasicOriginated.class)
  private Instant originated;

  @JSelectToRelated(RelSetOfDocumentsResponsible.class)
  private List<Responsible> responsible;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Connection extends JSelectRelatedConnection<SelectProjectChildSetsExpand> {

  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Responsible extends JSelectRelatedConnection<SelectResponsiblePerson> {

  }
}