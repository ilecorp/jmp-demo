package ru.demo.jmp.commons.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.attribute.AttrAge;
import ru.demo.jmp.commons.schema.attribute.AttrSAPID;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.relationship.RelProjectCompany;
import ru.ilecorp.jmp.core.admin.JObjectStates;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectFiles;
import ru.ilecorp.jmp.core.annotation.JSelectFromRelated;
import ru.ilecorp.jmp.core.annotation.JSelectStates;
import ru.ilecorp.jmp.core.domain.JFile;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;

@NoArgsConstructor
@Getter
@Setter
public class SelectPerson extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String login;
  @JSelectAttribute(AttrFirstName.class)
  private String firstName;
  @JSelectAttribute(AttrLastName.class)
  private String lastName;
  @JSelectAttribute(AttrEmail.class)
  private String email;
  @JSelectAttribute(AttrAge.class)
  private Long age;

  @JSelectStates
  private JObjectStates states;

  // to[Member].from
  @JSelectFromRelated(RelMember.class)
  private Company company;

  @JSelectFiles
  private List<JFile> files;

  @JSelectBasic(BasicOriginated.class)
  private Instant originated;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Company extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String shortCode;
    @JSelectAttribute(AttrEmail.class)
    private String email;

    @JSelectBasic(BasicFullTitle.class)
    private String fullTitle;

    // to[Client].from
    @JSelectFromRelated(RelProjectCompany.class)
    private Project project;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Project extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String shortCode;
    @JSelectAttribute(AttrSAPID.class)
    private String sapId;
  }
}
