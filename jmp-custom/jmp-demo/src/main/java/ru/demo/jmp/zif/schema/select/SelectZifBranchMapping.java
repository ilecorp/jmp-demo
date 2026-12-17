package ru.demo.jmp.zif.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.zif.schema.relationship.RelClassMapping;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;

@NoArgsConstructor
@Getter
@Setter
public class SelectZifBranchMapping extends JSelectObject {

  @JSelectToRelated(RelClassMapping.class)
  private SelectMapping mapping;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class SelectMapping extends JSelectObject {
    @JSelectBasic(BasicCode.class)
    private String targetType;

    public JType getTargetJType() {
      return JModel.getRequiredAdminByName(targetType);
    }
  }
}
