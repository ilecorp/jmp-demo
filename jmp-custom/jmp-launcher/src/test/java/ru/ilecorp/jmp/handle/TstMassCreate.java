package ru.ilecorp.jmp.handle;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import ru.demo.jmp.JMatrixExamplesApp;
import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JReal;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JTimeStamp;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JMigrationContextService;
import ru.ilecorp.jmp.core.exception.JLocalizedError;
import ru.ilecorp.jmp.core.schema.attribute.AttrEmail;
import ru.ilecorp.jmp.core.schema.attribute.AttrFirstName;
import ru.ilecorp.jmp.core.schema.attribute.AttrLastName;
import ru.ilecorp.jmp.core.schema.attribute.AttrMiddleName;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstReal;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.attribute.AttrTstTimestamp;
import ru.ilecorp.jmp.schema.domain.DomainPerson;
import ru.ilecorp.jmp.schema.policy.PolicyTstAll;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;

@SpringBootTest
@ContextConfiguration(classes = { JMatrixExamplesApp.class })
public class TstMassCreate {

  @Autowired
  private JMigrationContextService testContextService;

  @Test
  void massPersonGeneratorCrete() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    for (int i = 0; i < 500; i++) {
      JAttributeValues attrValues = randomPersonAttributes();

      DomainPerson personPV = new DomainPerson();
      personPV.changes().setAttributeValues(attrValues);

      JDataTypeValue email = attrValues.get(AttrEmail.INSTANCE);
      personPV.changes().setCode(((JString) email).getValue().split("@")[0] + "_new");

      try {
        personPV.create(ctx);
        personPV.promote(ctx);
      } catch (Exception ignored) {
      }
    }
  }

  @Test
  void massGeneratorCrete() throws JLocalizedError {
    JContext ctx = testContextService.createMigrationContext();

    for (int i = 0; i < 500; i++) {
      JDomainObject jDO = new JDomainObject();

      jDO.changes()
          .setAttributeValue(AttrTstString.INSTANCE, new JString("qqq"))
          .setAttributeValue(AttrTstInteger.INSTANCE, new JInteger(111))
          .setAttributeValue(AttrTstReal.INSTANCE, new JReal(111.222))
          .setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(true))
          .setAttributeValue(AttrTstTimestamp.INSTANCE, new JTimeStamp(Instant.now()));

      jDO.create(ctx, TypeTstAllNew.INSTANCE, PolicyTstAll.INSTANCE);
    }
  }

  private JAttributeValues randomPersonAttributes() {
    JAttributeValues attributeValues = new JAttributeValues();

    String lastName = generate(LAST_NAMES);
    String firstname = generate(FIRST_NAMES);
    String middleName = generate(MIDDLE_NAMES);
    String login = convertCyrilic(lastName) +
        convertCyrilic(firstname.substring(0, 1)) +
        convertCyrilic(middleName.substring(0, 1));
    String email = login + "@" + generate(DOMEN_NAMES);

    attributeValues.put(AttrLastName.INSTANCE, lastName);
    attributeValues.put(AttrFirstName.INSTANCE, firstname);
    attributeValues.put(AttrMiddleName.INSTANCE, middleName);
    attributeValues.put(AttrEmail.INSTANCE, email);

    return attributeValues;
  }

  private static String generate(List<String> list) {
    int random = ThreadLocalRandom.current().nextInt(0, list.size());
    return list.get(random);
  }

  public static String convertCyrilic(String message) {
    char[] abcCyr = { ' ', 'а', 'б', 'в', 'г', 'д', 'е', 'ж', 'з', 'ѕ', 'и', 'ј', 'к', 'л', 'љ', 'м', 'н', 'њ',
        'о', 'п', 'р', 'с', 'т', 'ќ', 'у', 'ф', 'х', 'ц', 'ч', 'џ', 'ш', 'А', 'Б', 'В', 'Г', 'Д', 'Е', 'Ж', 'З',
        'Ѕ', 'И', 'Ј', 'К', 'Л', 'Љ', 'М', 'Н', 'Њ', 'О', 'П', 'Р', 'С', 'Т', 'Ќ', 'У', 'Ф', 'Х', 'Ц', 'Ч', 'Џ', 'Ш',
        'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v',
        'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
        'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '1', '2', '3', '4', '5', '6', '7', '8', '9', '/', '-' };
    String[] abcLat = { " ", "a", "b", "v", "g", "d", "e", "zh", "z", "y", "i", "j", "k", "l", "q", "m", "n", "w",
        "o", "p", "r", "s", "t", "'", "u", "f", "h", "c", ";", "x", "{", "A", "B", "V", "G", "D", "E", "Zh", "Z",
        "Y", "I", "J", "K", "L", "Q", "M", "N", "W", "O", "P", "R", "S", "T", "KJ", "U", "F", "H", "C", ":", "X", "{",
        "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v",
        "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R",
        "S", "T", "U", "V", "W", "X", "Y", "Z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "/", "-" };
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < message.length(); i++) {
      for (int x = 0; x < abcCyr.length; x++) {
        if (message.charAt(i) == abcCyr[x]) {
          builder.append(abcLat[x]);
        }
      }
    }
    return builder.toString().toLowerCase();
  }

  private static final List<String> FIRST_NAMES = List.of("Макар", "Иван", "Владимир", "Олег", "Максим", "Руслан",
      "Роман", "Илья", "Дмитрий", "Данила");
  private static final List<String> MIDDLE_NAMES = List.of("Маркович", "Михайлович", "Георгиевич", "Даниилович",
      "Денисович", "Демьянович", "Александрович", "Дмитриевич", "Робертович", "Германович");
  private static final List<String> LAST_NAMES = List.of("Исаков", "Куликов", "Михайлов", "Румянцев",
      "Зайцев", "Лебедев", "Гаврилов", "Зубов", "Кузнецов");
  private static final List<String> DOMEN_NAMES = List.of("vynohie2.com", "jupaqau0.com", "vopalio7.com",
      "fasyduu5.com", "vurugeu9.com", "fycobye2.com", "qorabyo5.com", "xatamyo7.com", "jozipea5.com", "cozepyu7.com",
      "qukafai2.com", "zabowyo9.com", "segepae9.com", "pudewua5.com", "ziqajou6.com", "vurobiy8.com", "zibuhei5.com",
      "quzotei5.com", "jyhubia4.com", "hetemay2.com");
}
