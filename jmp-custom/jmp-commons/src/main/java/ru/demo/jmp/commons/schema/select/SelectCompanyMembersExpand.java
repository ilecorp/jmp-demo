package ru.demo.jmp.commons.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectCompanyMembersExpand extends JSelectObjectExpand<SelectCompanyMembersExpand.Connection> {
  @JSelectBasic(BasicCode.class)
  private String login;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectBasic(BasicFullTitle.class)
  private String fullName;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Connection extends JSelectRelatedConnection<SelectCompanyMembersExpand> {
    @JSelectAttribute(AttrPersonRole.class)
    private String role;
  }
}
