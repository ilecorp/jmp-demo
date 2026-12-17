package ru.ilecorp.jmp.schema.select;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.schema.attribute.AttrTstRefList;

@NoArgsConstructor
@Getter
@Setter
public class SelectTstRefList extends JSelectObject {

  @JSelectAttribute(AttrTstRefList.class)
  private List<Ref> refs;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class Ref extends JSelectObject {
    @JSelectBasic(BasicTitle.class)
    private String title;
  }
}
