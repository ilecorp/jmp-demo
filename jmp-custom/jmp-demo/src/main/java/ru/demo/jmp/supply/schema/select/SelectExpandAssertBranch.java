package ru.demo.jmp.supply.schema.select;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.supply.schema.relationship.RelAssertBranch;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectExpandAssertBranch extends JSelectObjectExpand<SelectExpandAssertBranch.Connection> {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectToRelated(RelAssertBranch.class)
  private List<SelectToRelated> toRelated;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Connection extends JSelectRelatedConnection<SelectExpandAssertBranch> {

  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectToRelated extends JSelectRelatedConnection<JSelectObject> {

  }

  public String getDisplay() {
    return StringUtils.isNotEmpty(getTitle()) ? getTitle() : getCode();
  }
}
