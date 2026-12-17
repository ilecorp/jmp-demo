package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import ru.demo.jmp.commons.schema.attribute.AttrAttA;
import ru.demo.jmp.commons.schema.attribute.AttrAttB;
import ru.demo.jmp.commons.schema.attribute.AttrAttC;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.schema.policy.PolicyTstPolicyA;
import ru.ilecorp.jmp.schema.policy.PolicyTstPolicyA2;
import ru.ilecorp.jmp.schema.policy.PolicyTstPolicyC;
import ru.ilecorp.jmp.schema.type.TypeTstB;
import ru.ilecorp.jmp.schema.type.TypeTstC;
import ru.ilecorp.jmp.schema.type.TypeTypeA;

public class TestSubTypes extends TstBaseApp {

  /*
   * type A extends JType => getSubTypes return B,C
   * type B extends A => getSubTypes return C
   * type C extends B => getSubTypes return empty
   * 
   * policy A allow A type => containsType(A/B/C)=true
   * policy A2 allow A type => containsType(A/B/C)=true
   * policy B allow B type => containsType(B)=true
   * policy C allow C type => containsType(C)=true
   */

  @Test
  void testThatSubTypesAttributeExtends() {
    assertTrue(TypeTstC.INSTANCE.getAllAttributes().contains(AttrAttC.INSTANCE));
    assertTrue(TypeTstC.INSTANCE.getAllAttributes().contains(AttrAttB.INSTANCE));
    assertTrue(TypeTstC.INSTANCE.getAllAttributes().contains(AttrAttA.INSTANCE));
  }

  @Test
  void testThatSubTypesContainsPolicy() {
    assertTrue(PolicyTstPolicyA.INSTANCE.containsType(TypeTypeA.INSTANCE));
    assertTrue(PolicyTstPolicyA.INSTANCE.containsType(TypeTstB.INSTANCE));
    assertTrue(PolicyTstPolicyA.INSTANCE.containsType(TypeTstC.INSTANCE));
  }

  @Test
  void testThatSubTypesContainsInAdminList() {
    Set<JType> allTypes = JModel.getAdminListByClass(JType.class);

    assertTrue(allTypes.contains(TypeTypeA.INSTANCE));
    assertTrue(allTypes.contains(TypeTstB.INSTANCE));
    assertTrue(allTypes.contains(TypeTstC.INSTANCE));

    assertTrue(TypeTypeA.INSTANCE.getSubTypes().contains(TypeTstB.INSTANCE));
    assertTrue(TypeTypeA.INSTANCE.getSubTypes().contains(TypeTstC.INSTANCE));

    assertFalse(TypeTypeA.INSTANCE.getSubTypes().contains(TypeTypeA.INSTANCE));
  }

  @Test
  void testThatTypeReturnAllPolicies() {
    assertTrue(TypeTypeA.INSTANCE.getPolicies().contains(PolicyTstPolicyA.INSTANCE));
    assertTrue(TypeTypeA.INSTANCE.getPolicies().contains(PolicyTstPolicyA2.INSTANCE));

    assertTrue(TypeTstB.INSTANCE.getPolicies().contains(PolicyTstPolicyA.INSTANCE));
    assertTrue(TypeTstB.INSTANCE.getPolicies().contains(PolicyTstPolicyA2.INSTANCE));

    assertFalse(TypeTstB.INSTANCE.getPolicies().contains(PolicyTstPolicyC.INSTANCE));

    assertTrue(TypeTstC.INSTANCE.getPolicies().contains(PolicyTstPolicyA.INSTANCE));
    assertTrue(TypeTstC.INSTANCE.getPolicies().contains(PolicyTstPolicyA2.INSTANCE));
    assertTrue(TypeTstC.INSTANCE.getPolicies().contains(PolicyTstPolicyC.INSTANCE));
  }
}
