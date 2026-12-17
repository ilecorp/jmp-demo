package ru.demo.jmp.commons.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.IJSelectOrganizationDataCache;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectOrganizationDataCache extends JSelectObject implements IJSelectOrganizationDataCache {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicFullCode.class)
  private String fullCode;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectBasic(BasicFullTitle.class)
  private String fullTitle;
}
