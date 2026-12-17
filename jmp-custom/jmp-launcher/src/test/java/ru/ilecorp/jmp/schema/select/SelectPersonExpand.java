package ru.ilecorp.jmp.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.attribute.AttrSAPID;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.schema.relationship.RelTstReference;

@NoArgsConstructor
@Getter
@Setter
public final class SelectPersonExpand extends JSelectObjectExpand<SelectPersonExpand.Child> {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectAttribute(AttrEmail.class)
  private String email;

  @JSelectAttribute(AttrSAPID.class)
  private String sapId;

  @JSelectToRelated(RelTstReference.class)
  private List<ReferenceConnection> refs;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Child extends JSelectRelatedConnection<SelectPersonExpand> {
    @JSelectBasic(BasicOriginated.class)
    private Instant originated;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class ReferenceConnection extends JSelectRelatedConnection<Ref> {

  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Ref extends JSelectObject {
    @JSelectBasic(BasicTitle.class)
    private String title;
  }
}
