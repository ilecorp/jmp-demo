package ru.demo.jmp.zif.schema.type;

import java.util.Set;

import ru.demo.jmp.zif.schema.attribute.AttrTireLocation;
import ru.demo.jmp.zif.schema.policy.PolicyTire;
import ru.demo.jmp.zif.schema.relationship.RelVehicleTire;
import ru.demo.jmp.zif.schema.ui.form.FormDumpTruckCreate;
import ru.demo.jmp.zif.schema.ui.navigator.NaviDumpTrack;
import ru.ilecorp.jmp.core.admin.IJTypeFormCreate;
import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSnapshotChanges;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;

@JModelPart
public class TypeDumpTruck extends TypeVehicle implements IJTypeFormCreate {
  public final static TypeDumpTruck INSTANCE = new TypeDumpTruck();

  @Override
  protected Set<JAttribute> defineAttributes() {
    return Set.of();
  }

  @Override
  public String getDescription() {
    return "Самосвалы";
  }

  @Override
  public JMenu getNavigator() {
    return NaviDumpTrack.INSTANCE;
  }

  @Override
  public JForm getFormCreate() {
    return FormDumpTruckCreate.INSTANCE;
  }

  @Override
  public void createAction(JContext ctx, JSnapshotChanges changeSet) {
    JDomainObject vehicle = new JDomainObject(changeSet.getId());

    // String[] locations = { "FL", "FR", "RL", "RR" };
    for (String location : AttrTireLocation.INSTANCE.getChoices()) {
      JDomainObject tire = new JDomainObject();
      tire.changes()
          .setCode(((String) changeSet.getBasics().get(BasicCode.INSTANCE)) + "-LOCATION-" + location);
      tire.create(ctx, TypeTire.INSTANCE, PolicyTire.INSTANCE);

      JDomainConnection cTire = new JDomainConnection();
      cTire.changes().setAttributeValue(AttrTireLocation.INSTANCE, location);
      cTire.create(ctx, RelVehicleTire.INSTANCE, vehicle, tire);
    }
  }
}
