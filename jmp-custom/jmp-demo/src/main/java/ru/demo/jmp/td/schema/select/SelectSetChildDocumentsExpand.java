package ru.demo.jmp.td.schema.select;

import java.time.Instant;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.td.schema.attribute.AttrNumberOfSheets;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicModified;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectSetChildDocumentsExpand extends JSelectObjectExpand<SelectSetChildDocumentsExpand.ExpandConnection> {
  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicDescription.class)
  private String description;
  @JSelectAttribute(AttrNumberOfSheets.class)
  private Long numberOfSheets;
  @JSelectBasic(BasicModified.class)
  private Instant modified;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class ExpandConnection extends JSelectRelatedConnection<SelectSetChildDocumentsExpand> {

  }
}