package ru.demo.jmp.commons.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.attribute.AttrSAPID;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectProject extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String shortCode;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectBasic(BasicFullTitle.class)
  private String fullTitle;

  @JSelectBasic(BasicDescription.class)
  private String description;

  @JSelectBasic(BasicOriginated.class)
  private Instant originated;

  @JSelectAttribute(AttrSAPID.class)
  private String sapId;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class CompanyOID extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String shortCode;

    @JSelectBasic(BasicTitle.class)
    private String title;

    @JSelectAttribute(AttrEmail.class)
    private String email;

    @JSelectBasic(BasicFullTitle.class)
    private String fullTitle;

    // to[Client]
    @JSelectToRelated(RelMember.class)
    private List<PersonCID> personCIDs;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class PersonCID extends JSelectRelatedConnection<Person> {
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Person extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String login;
    @JSelectAttribute(AttrFirstName.class)
    private String firstName;
    @JSelectAttribute(AttrLastName.class)
    private String lastName;
    @JSelectAttribute(AttrEmail.class)
    private String email;
  }
}
