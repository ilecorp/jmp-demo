package ru.demo.jmp.zif.schema.select;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.zif.schema.attribute.AttrTireLocation;
import ru.demo.jmp.zif.schema.relationship.RelVehicleTire;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.annotation.JSelectToRelated;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;

@NoArgsConstructor
@Getter
@Setter
public class SelectVehicleWithTires extends JSelectObject {

  @JSelectToRelated(RelVehicleTire.class)
  private List<ConnectionTire> tires;

  @NoArgsConstructor
  @Getter
  @Setter
  public static class ConnectionTire extends JSelectRelatedConnection<SelectTire> {
    @JSelectAttribute(AttrTireLocation.class)
    private String location;
  }
}
