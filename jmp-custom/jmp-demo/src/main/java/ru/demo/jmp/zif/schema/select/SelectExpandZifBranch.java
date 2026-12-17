package ru.demo.jmp.zif.schema.select;

import java.time.Instant;

import org.apache.commons.lang3.StringUtils;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.zif.schema.relationship.RelClassMapping;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectExpandZifBranch extends JSelectObjectExpand<SelectExpandZifBranch.Connection> {

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicRelease.class)
  private String release;

  @JSelectToRelated(RelClassMapping.class)
  private SelectMapping mapping;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Connection extends JSelectRelatedConnection<SelectExpandZifBranch> {
    @JSelectBasic(BasicOriginated.class)
    private Instant originated;
  }

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectMapping extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String targetType;
  }

  public String getDisplay() {
    return StringUtils.isNotEmpty(getTitle()) ? getTitle() : getCode();
  }
}
