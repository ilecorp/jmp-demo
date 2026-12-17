package ru.demo.jmp.zif.schema.select;

import java.time.Instant;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.zif.schema.attribute.AttrTireInstall;
import ru.demo.jmp.zif.schema.attribute.AttrTireLocation;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementFact;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementPlan;
import ru.demo.jmp.zif.schema.attribute.AttrTireReplacementReason;
import ru.demo.jmp.zif.schema.relationship.RelTireBrand;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectBasic;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicRelease;

@NoArgsConstructor
@Getter
@Setter
public class SelectTire extends JSelectObject {
  @JSelectBasic(BasicCode.class)
  private String code;
  @JSelectBasic(BasicRelease.class)
  private String release;

  @JSelectAttribute(AttrTireInstall.class)
  private Instant firstInstall;
  @JSelectAttribute(AttrTireReplacementPlan.class)
  private Instant replacementPlan;
  @JSelectAttribute(AttrTireReplacementFact.class)
  private Instant replacementFact;
  @JSelectAttribute(AttrTireReplacementReason.class)
  private String replacementReason;

  @JSelectToRelated(RelTireBrand.class)
  private List<ConnectionBrand> tireBrand;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class ConnectionBrand extends JSelectRelatedConnection<SelectTireBrand> {
    @JSelectAttribute(AttrTireLocation.class)
    private String location;
  }
}
