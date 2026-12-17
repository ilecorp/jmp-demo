package ru.ilecorp.jmp.schema.select;

import java.util.List;
import java.util.Set;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.ilecorp.jmp.core.annotation.JSelectFromRelated;
import ru.ilecorp.jmp.core.annotation.JSelectTags;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;

@NoArgsConstructor
@Getter
@Setter
public class SelectTagTestFull extends JSelectObject {

  @JSelectTags
  private Set<String> tags;

  // to[Member]
  @JSelectFromRelated(RelMember.class)
  private List<SelectMember> members;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectMember extends JSelectRelatedConnection<SelectCompany> {
    @JSelectTags
    private Set<String> tags;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectCompany extends JSelectObject {

    @JSelectTags
    private Set<String> tags;
  }
}
