package ru.demo.jmp.supply.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.demo.jmp.supply.schema.attribute.AttrAssertPosition;
import ru.demo.jmp.supply.schema.attribute.AttrManufacturer;
import ru.demo.jmp.supply.schema.attribute.AttrSAPCode;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JSelectObjectExpand;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;

@NoArgsConstructor
@Getter
@Setter
public class SelectAssemblyPart extends JSelectObjectExpand<SelectAssemblyPart.JSEConnection> {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectBasic(BasicTitle.class)
  private String title;

  @JSelectAttribute(AttrAssertPosition.class)
  private String position;

  @JSelectAttribute(AttrManufacturer.class)
  private String manufacturer;

  @JSelectBasic(BasicFullCode.class)
  private String codeOfManufacturer;

  @JSelectAttribute(AttrSAPCode.class)
  private String sapCode;

  @JSelectBasic(BasicFullTitle.class)
  private String fullTitle;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class JSEConnection extends JSelectRelatedConnection<SelectAssemblyPart> {

  }
}