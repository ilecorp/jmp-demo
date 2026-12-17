package ru.ilecorp.jmp.schema.select;

import java.time.Instant;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JIntegerRange;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JRealRange;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JStringMulti;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStampRange;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstIntegerRange;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstRealRange;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringMulti;
import ru.ilecorp.jmp.schema.attribute.AttrTstStringMultiEmpty;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestampRange;

@NoArgsConstructor
@Getter
@Setter
public class SelectTstFull extends JSelectObject {

  @JSelectBasic(BasicCode.class)
  private String code;

  @JSelectAttribute(AttrTstString.class)
  private String tstString;
  @JSelectAttribute(AttrTstStringMulti.class)
  private JStringMulti tstStringMulti;

  @JSelectAttribute(AttrTstStringMultiEmpty.class)
  private JStringMulti tstStringMultiEmpty;

  @JSelectAttribute(AttrTstTimestamp.class)
  private Instant tstTimestamp;
  @JSelectAttribute(AttrTstTimestampRange.class)
  private JTimeStampRange tstTimestampRange;

  @JSelectAttribute(AttrTstBoolean.class)
  private boolean tstBool;

  @JSelectAttribute(AttrTstInteger.class)
  private Long tstInteger;

  @JSelectAttribute(AttrTstIntegerRange.class)
  private JIntegerRange tstIntegerRange;

  @JSelectAttribute(AttrTstReal.class)
  private Double tstReal;

  @JSelectAttribute(AttrTstRealRange.class)
  private JRealRange tstRealRange;
}
