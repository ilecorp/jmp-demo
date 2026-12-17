package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import ru.ilecorp.jmp.core.admin.JAttribute;
import ru.ilecorp.jmp.core.admin.JAttributeValues;
import ru.ilecorp.jmp.core.admin.JDomainHistory.Action;
import ru.ilecorp.jmp.core.admin.JDomainTags;
import ru.ilecorp.jmp.core.admin.JPromoteInfo;
import ru.ilecorp.jmp.core.admin.JRelationship;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.domain.IJDBColumn;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDbSchema;
import ru.ilecorp.jmp.core.domain.JDomain;
import ru.ilecorp.jmp.core.domain.JDomainConnection;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JModelRemovalConfig;
import ru.ilecorp.jmp.core.domain.JSelectObject;
import ru.ilecorp.jmp.core.schema.basic.BasicPolicyState;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.AttrRemovedInteger;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.AttrRemovedString;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelAttrHolder;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelConnectionToConnection;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelConnectionToType;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelKept;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelPhysicalDelete;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelRemoved;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RelTypeToConnection;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RemovalPolicy;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RemovalPolicy.StateNew;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.RemovalPolicy.StateRemoved;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.TypeAttrHolder;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.TypeKept;
import ru.ilecorp.jmp.schema.type.TypeModelPhysicalDelete.TypeRemoved;

public class TestModelPhysicalDelete extends TstBaseApp {

  @Autowired
  private JModelRemovalConfig modelRemovalConfig;

  @Autowired
  private JdbcTemplate jdbcTemplate;

  private final String testTag = UUID.randomUUID().toString();
  private final JDomainTags tags = JDomainTags.of(testTag);

  // Проверяет удаление устаревшего типа вместе со связью и сохранение контрольных
  // данных.
  @Test
  //
  void deleteObjectsOfRemovedTypeWithDependencies() {
    JContext ctx = testContextService.createMigrationContext();

    JDomainObject removedObject = createObject(ctx, TypeRemoved.INSTANCE);
    JDomainObject keptObject = createObject(ctx, TypeKept.INSTANCE);

    JAttributeValues connectionValues = new JAttributeValues();
    connectionValues.put(AttrTstString.INSTANCE, new JString(testTag));
    connectionValues.put(AttrTstInteger.INSTANCE, new JInteger(2));

    JDomainConnection connection = new JDomainConnection();
    connection.changes()
        .setTags(tags)
        .setAttributeValues(connectionValues);
    connection.create(ctx, RelPhysicalDelete.INSTANCE, removedObject, keptObject);

    modelRemovalConfig.delete();

    assertEquals(0, countById(JDbSchema.Table.objects, JDbSchema.Objects.id, removedObject.getId()));
    assertEquals(0, countById(JDbSchema.Table.connections, JDbSchema.Connections.id, connection.getId()));

    assertDependenciesDeleted(removedObject.getId());
    assertDependenciesDeleted(connection.getId());

    assertTrue(keptObject.exists(ctx));

    assertEquals(1, keptObject.selectFiles(ctx).size());
    assertEquals(2, keptObject.selectAttributeValues(ctx).size());
    assertEquals(1, keptObject.selectTags(ctx).size());
  }

  // Проверяет рекурсивное удаление цепочки устаревших связей с сохранением
  // независимых связей.
  @Test
  void deleteConnectionsOfRemovedRelationshipWithDependencies() {
    JContext ctx = testContextService.createMigrationContext();
    JDomainObject from = createObject(ctx, TypeKept.INSTANCE);
    JDomainObject to = createObject(ctx, TypeKept.INSTANCE);

    JDomainConnection removedConnection = createConnection(ctx, RelRemoved.INSTANCE, from, to);
    JDomainConnection keptConnection = createConnection(ctx, RelKept.INSTANCE, from, to);
    JDomainConnection typeToConnection = createConnection(ctx, RelTypeToConnection.INSTANCE, from, removedConnection);
    JDomainConnection connectionToType = createConnection(ctx, RelConnectionToType.INSTANCE, typeToConnection, to);
    JDomainConnection connectionToConnection = createConnection(ctx, RelConnectionToConnection.INSTANCE,
        connectionToType, typeToConnection);
    JDomainConnection keptDependent = createConnection(ctx, RelTypeToConnection.INSTANCE, from, keptConnection);

    List<JDomainConnection> removedChain = List.of(
        removedConnection, typeToConnection, connectionToType, connectionToConnection);
    List<JDomainConnection> keptChain = List.of(keptConnection, keptDependent);

    modelRemovalConfig.delete();

    removedChain.forEach(connection -> {
      assertEquals(0, countById(JDbSchema.Table.connections, JDbSchema.Connections.id, connection.getId()));
      assertDependenciesDeleted(connection.getId());
    });
    keptChain.forEach(connection -> {
      assertEquals(1, countById(JDbSchema.Table.connections, JDbSchema.Connections.id, connection.getId()));
      assertEquals(2, connection.selectAttributeValues(ctx).size());
      assertEquals(1, connection.selectTags(ctx).size());
    });
    assertEquals(1, countById(JDbSchema.Table.objects, JDbSchema.Objects.id, from.getId()));
    assertEquals(1, countById(JDbSchema.Table.objects, JDbSchema.Objects.id, to.getId()));
  }

  // Проверяет удаление устаревших атрибутов из JSONB и таблицы attribute_values.
  @Test
  void deleteAttributesFromJsonbAndAttributeValues() {
    JContext ctx = testContextService.createMigrationContext();
    JDomainObject object = createObject(ctx, TypeAttrHolder.INSTANCE);
    JDomainObject endpoint = createObject(ctx, TypeAttrHolder.INSTANCE);

    object.changes()
        .setAttributeValue(AttrRemovedString.INSTANCE, new JString(testTag))
        .setAttributeValue(AttrRemovedInteger.INSTANCE, new JInteger(3));
    object.applyChanges(ctx);

    JAttributeValues connectionValues = new JAttributeValues();
    connectionValues.put(AttrTstString.INSTANCE, new JString(testTag));
    connectionValues.put(AttrTstInteger.INSTANCE, new JInteger(4));
    connectionValues.put(AttrRemovedString.INSTANCE, new JString(testTag));
    connectionValues.put(AttrRemovedInteger.INSTANCE, new JInteger(5));

    JDomainConnection connection = new JDomainConnection();
    connection.changes().setAttributeValues(connectionValues);
    connection.create(ctx, RelAttrHolder.INSTANCE, object, endpoint);

    assertEquals(2, countById(JDbSchema.Table.attribute_values, JDbSchema.AttrValues.data_id, object.getId()));
    assertEquals(1, countAttributeValue(object.getId(), AttrRemovedInteger.INSTANCE));
    assertEquals(1, countAttributeValue(object.getId(), AttrTstInteger.INSTANCE));
    assertEquals(1, countAttributeValue(connection.getId(), AttrRemovedInteger.INSTANCE));
    assertEquals(1, countAttributeValue(connection.getId(), AttrTstInteger.INSTANCE));
    assertJsonKeyCount(JDbSchema.Table.objects, JDbSchema.Objects.id, JDbSchema.Objects.attribute_values,
        object.getId(), AttrRemovedString.INSTANCE, 1);
    assertJsonKeyCount(JDbSchema.Table.objects, JDbSchema.Objects.id, JDbSchema.Objects.attribute_values,
        object.getId(), AttrTstString.INSTANCE, 1);
    assertJsonKeyCount(JDbSchema.Table.objects, JDbSchema.Objects.id, JDbSchema.Objects.attribute_values,
        object.getId(), AttrRemovedInteger.INSTANCE, 0);
    assertJsonKeyCount(JDbSchema.Table.connections, JDbSchema.Connections.id, JDbSchema.Connections.attribute_values,
        connection.getId(), AttrRemovedString.INSTANCE, 1);
    assertJsonKeyCount(JDbSchema.Table.connections, JDbSchema.Connections.id, JDbSchema.Connections.attribute_values,
        connection.getId(), AttrTstString.INSTANCE, 1);

    modelRemovalConfig.delete();

    assertEquals(1, countById(JDbSchema.Table.attribute_values, JDbSchema.AttrValues.data_id, object.getId()));
    assertEquals(0, countAttributeValue(object.getId(), AttrRemovedInteger.INSTANCE));
    assertEquals(1, countAttributeValue(object.getId(), AttrTstInteger.INSTANCE));
    assertEquals(0, countAttributeValue(connection.getId(), AttrRemovedInteger.INSTANCE));
    assertEquals(1, countAttributeValue(connection.getId(), AttrTstInteger.INSTANCE));
    assertJsonKeyCount(JDbSchema.Table.objects, JDbSchema.Objects.id, JDbSchema.Objects.attribute_values,
        object.getId(), AttrRemovedString.INSTANCE, 0);
    assertJsonKeyCount(JDbSchema.Table.objects, JDbSchema.Objects.id, JDbSchema.Objects.attribute_values,
        object.getId(), AttrTstString.INSTANCE, 1);
    assertJsonKeyCount(JDbSchema.Table.connections, JDbSchema.Connections.id, JDbSchema.Connections.attribute_values,
        connection.getId(), AttrRemovedString.INSTANCE, 0);
    assertJsonKeyCount(JDbSchema.Table.connections, JDbSchema.Connections.id, JDbSchema.Connections.attribute_values,
        connection.getId(), AttrTstString.INSTANCE, 1);
    assertEquals(1, countById(JDbSchema.Table.objects, JDbSchema.Objects.id, object.getId()));
  }

  // Проверяет перевод статуса, очистку object_states и запись истории.
  @Test
  void deleteRemovedStateAndRestoreInitialState() {
    JContext ctx = testContextService.createMigrationContext();
    JDomainObject legacyObject = createObject(ctx, TypeKept.INSTANCE);
    JDomainObject controlObject = createObject(ctx, TypeKept.INSTANCE);

    setLegacyState(ctx, legacyObject);
    setLegacyExternalState(controlObject);

    int legacyHistoryCount = countById(JDbSchema.Table.history, JDbSchema.History.data_id, legacyObject.getId());
    int controlHistoryCount = countById(JDbSchema.Table.history, JDbSchema.History.data_id, controlObject.getId());

    modelRemovalConfig.delete();

    JSelectObject migrated = legacyObject.select(ctx, JSelectObject.class);
    assertEquals(StateNew.INSTANCE, migrated.getState());
    assertNull(migrated.getExternalState());
    JSelectObject control = controlObject.select(ctx, JSelectObject.class);
    assertEquals(StateNew.INSTANCE, control.getState());
    assertNull(control.getExternalState());

    for (JDomainObject object : List.of(legacyObject, controlObject)) {
      assertEquals(1, countById(JDbSchema.Table.object_states, JDbSchema.States.object_id, object.getId()));
    }
    JPromoteInfo migratedState = legacyObject.selectStates(ctx).get(StateNew.INSTANCE);

    assertEquals(ctx.getId(), migratedState.who());
    assertNull(migratedState.end());
    assertNull(migratedState.externalState());

    assertEquals(legacyHistoryCount + 1, countById(JDbSchema.Table.history, JDbSchema.History.data_id, legacyObject.getId()));
    assertEquals(controlHistoryCount, countById(JDbSchema.Table.history, JDbSchema.History.data_id, controlObject.getId()));
    assertTrue(legacyObject.selectHistory(ctx).stream()
        .anyMatch(history -> history.action() == Action.DEMOTE
            && BasicPolicyState.INSTANCE.getName().equals(history.what())
            && StateNew.INSTANCE.getName().equals(history.newValue())
            && ctx.getId().equals(history.who())
            && Boolean.TRUE.equals(history.asAdmin())));
  }

  // Создаёт тестовую связь с общими атрибутами и уникальным тегом.
  private JDomainConnection createConnection(JContext ctx, JRelationship relationship, JDomain from, JDomain to) {
    JAttributeValues values = new JAttributeValues();
    values.put(AttrTstString.INSTANCE, new JString(testTag));
    values.put(AttrTstInteger.INSTANCE, new JInteger(2));

    JDomainConnection connection = new JDomainConnection();
    connection.changes()
        .setTags(tags)
        .setAttributeValues(values);
    connection.create(ctx, relationship, from, to);
    return connection;
  }

  // Создаёт тестовый объект с атрибутами, тегами и файлом.
  private JDomainObject createObject(JContext ctx, JType type) {
    JAttributeValues attributeValues = new JAttributeValues();
    attributeValues.put(AttrTstString.INSTANCE, new JString(testTag));
    attributeValues.put(AttrTstInteger.INSTANCE, new JInteger(1));

    JDomainObject object = new JDomainObject();
    object.changes()
        .setTags(tags)
        .setAttributeValues(attributeValues);
    object.create(ctx, type, RemovalPolicy.INSTANCE);
    object.checkin(
        ctx,
        new ByteArrayInputStream("test file".getBytes(StandardCharsets.UTF_8)),
        FileTypeGeneric.INSTANCE,
        "file.txt");
    return object;
  }

  // Имитирует объект, у которого текущий и внешний статусы ссылаются на удаляемый
  // статус.
  private void setLegacyState(JContext ctx, JDomainObject object) {
    jdbcTemplate.update(
        "insert into " + JDbSchema.Table.object_states.name() + " (" + JDbSchema.States.object_id.name() + ", "
            + JDbSchema.States.policy_state.name() + ", " + JDbSchema.States.user_id.name() + ", "
            + JDbSchema.States.state_start.name() + ") values (?, ?, ?, now())",
        object.getId(), StateRemoved.INSTANCE.getName(), ctx.getId());
    jdbcTemplate.update(
        "update " + JDbSchema.Table.objects.name() + " set " + JDbSchema.Objects.policy_state.name() + " = ?, "
            + JDbSchema.Objects.external_policy_state.name() + " = ? where " + JDbSchema.Objects.id.name() + " = ?",
        StateRemoved.INSTANCE.getName(), StateRemoved.INSTANCE.getName(), object.getId());
  }

  // Устанавливает только удаляемый внешний статус, не меняя текущий.
  private void setLegacyExternalState(JDomainObject object) {
    jdbcTemplate.update(
        "update " + JDbSchema.Table.objects.name() + " set " + JDbSchema.Objects.external_policy_state.name() + " = ? where "
            + JDbSchema.Objects.id.name() + " = ?",
        StateRemoved.INSTANCE.getName(), object.getId());
  }

  // Проверяет физическое удаление всех отслеживаемых зависимостей.
  private void assertDependenciesDeleted(UUID id) {
    assertEquals(0, countById(JDbSchema.Table.attribute_values, JDbSchema.AttrValues.data_id, id));
    assertEquals(0, countById(JDbSchema.Table.history, JDbSchema.History.data_id, id));
    assertEquals(0, countById(JDbSchema.Table.files, JDbSchema.Files.object_id, id));
    assertEquals(0, countById(JDbSchema.Table.tags, JDbSchema.Tags.data_id, id));
    assertEquals(0, countById(JDbSchema.Table.object_states, JDbSchema.States.object_id, id));
  }

  // Считает строки таблицы по колонке ID.
  private int countById(JDbSchema.Table table, IJDBColumn column, UUID id) {
    Integer count = jdbcTemplate.queryForObject(
        "select count(*) from " + table.name() + " where " + column.name() + " = ?",
        Integer.class,
        id);
    return count == null ? 0 : count;
  }

  // Считает EAV-записи для доменного объекта и атрибута.
  private int countAttributeValue(UUID dataId, JAttribute attribute) {
    Integer count = jdbcTemplate.queryForObject(
        "select count(*) from " + JDbSchema.Table.attribute_values.name() + " where " + JDbSchema.AttrValues.data_id.name()
            + " = ? and " + JDbSchema.AttrValues.attribute.name() + " = ?",
        Integer.class,
        dataId,
        attribute.getName());
    return count == null ? 0 : count;
  }

  // Проверяет наличие ключа атрибута в JSONB.
  private void assertJsonKeyCount(JDbSchema.Table table, IJDBColumn idColumn, IJDBColumn attributeValuesColumn, UUID id,
      JAttribute attribute, int expected) {
    Integer count = jdbcTemplate.queryForObject(
        "select count(*) from " + table.name() + " where " + idColumn.name() + " = ? and jsonb_exists("
            + attributeValuesColumn.name() + ", ?)",
        Integer.class,
        id,
        attribute.getName());
    assertEquals(expected, count == null ? 0 : count);
  }
}
