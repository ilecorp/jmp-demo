package ru.ilecorp.jmp.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.td.schema.attribute.AttrProjectPlanEnd;
import ru.demo.jmp.td.schema.relationship.RelProjectSet;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectProject extends JSelectObject {
  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectAttribute(AttrProjectPlanEnd.class)
  private Instant planEnd;

  @JSelectToRelated(RelProjectSet.class)
  private List<Set> sets;

  public static class Set extends JSelectRelatedConnection<JSelectObject> {

  }

}
