package ru.demo.jmp.td.schema.select;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.commons.schema.select.SelectResponsiblePerson;
import ru.demo.jmp.td.schema.attribute.AttrNumberOfSheets;
import ru.demo.jmp.td.schema.relationship.RelDocument;
import ru.demo.jmp.td.schema.relationship.RelProjectSet;
import ru.demo.jmp.td.schema.relationship.RelSetOfDocumentsResponsible;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFromRelated;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectDocument extends JSelectObject {
  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectBasic(BasicTitle.class)
  private String title;
  @JSelectBasic(BasicDescription.class)
  private String description;
  @JSelectAttribute(AttrNumberOfSheets.class)
  private Long numberOfSheets;
  @JSelectFromRelated(RelDocument.class)
  private SelectSetOfDocuments set;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectSetOfDocuments extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String code;
    @JSelectBasic(BasicRelease.class)
    private String release;
    @JSelectBasic(BasicTitle.class)
    private String title;
    @JSelectBasic(BasicDescription.class)
    private String description;
    @JSelectAttribute(AttrNumberOfSheets.class)
    private Long numberOfSheets;

    @JSelectToRelated(RelSetOfDocumentsResponsible.class)
    private List<SelectResponsible> responsibles;

    @JSelectFromRelated(RelProjectSet.class)
    private SelectProject project;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectProject extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String code;
    @JSelectBasic(BasicTitle.class)
    private String title;
    @JSelectBasic(BasicDescription.class)
    private String description;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectResponsible extends JSelectRelatedConnection<SelectResponsiblePerson> {

  }
}
