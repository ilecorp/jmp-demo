package ru.ilecorp.jmp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import jakarta.annotation.PostConstruct;
import ru.demo.jmp.schema.ui.menu.MenuMyActions;
import ru.demo.jmp.schema.ui.menu.MenuMyDesk;
import ru.ilecorp.jmp.core.admin.JFancyTree;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.config.IJModelConfig;
import ru.ilecorp.jmp.core.controller.JUiBaseController;
import ru.ilecorp.jmp.core.controller.JUiFormController;
import ru.ilecorp.jmp.core.controller.JUiMenuController;
import ru.ilecorp.jmp.core.controller.JUiPortalController;
import ru.ilecorp.jmp.core.controller.JUiTableController;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryDomain;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAddRow;
import ru.ilecorp.jmp.schema.domain.DomainTstUi;
import ru.ilecorp.jmp.schema.select.SelectTstUi;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;
import ru.ilecorp.jmp.schema.ui.form.FormTstUi;
import ru.ilecorp.jmp.schema.ui.menu.MenuTstUiActions;
import ru.ilecorp.jmp.schema.ui.menu.MenuTstUiDesk;
import ru.ilecorp.jmp.schema.ui.navigator.NaviTstUi;
import ru.ilecorp.jmp.schema.ui.portal.PortalTstUi;
import ru.ilecorp.jmp.schema.ui.table.TableTstUi;
import ru.ilecorp.jmp.schema.ui.tree.TreeTstUi;

public class TestUiModel extends TstBaseApp {

  @Autowired
  private IJModelConfig modelConfig;

  @Autowired
  private ObjectMapper objectMapper;

  private JUiBaseController baseController;
  private final JUiFormController formController = new JUiFormController();
  private final JUiMenuController menuController = new JUiMenuController();
  private final JUiPortalController portalController = new JUiPortalController();
  private final JUiTableController tableController = new JUiTableController();

  private final Path fixturesDirectory = Path.of(System.getProperty("basedir"))
      .resolve("../../vue-app/tests/fixtures")
      .normalize();
  private final Map<String, String> replacements = new LinkedHashMap<>();

  @PostConstruct
  void initControllers() {
    baseController = new JUiBaseController(modelConfig);
  }

  @Test
  void testUiModelLifecycle() throws IOException {
    JContext ctx = testContextService.createMigrationContext();
    List<DomainTstUi> objects = createObjects(ctx, 5);
    objects.forEach(object -> registerObject(object.getId().toString(), objects.indexOf(object) + 1));

    verifyMenus(ctx);
    UUID createdOid = verifyFormCreateAndSubmit(ctx, objects.getFirst());
    verifyTableAndDelete(ctx, createdOid);
    verifyPortalNavigatorAndTree(ctx, objects.getFirst());

    try (var files = Files.list(fixturesDirectory)) {
      assertTrue(files.count() >= 20);
    }
  }

  private List<DomainTstUi> createObjects(JContext ctx, int count) {
    List<DomainTstUi> objects = new ArrayList<>();
    ctx.services().getTxUpdate().executeWithoutResult(status -> {
      for (int index = 1; index <= count; index++) {
        DomainTstUi object = new DomainTstUi();
        object.create(ctx, index);
        objects.add(object);
      }
    });

    return objects;
  }

  private void verifyMenus(JContext ctx) throws IOException {
    JRequestParams requestParams = new JRequestParams();
    assertTrue(MenuMyDesk.INSTANCE.resolveChildItems(ctx, requestParams).contains(MenuTstUiDesk.INSTANCE));
    assertTrue(MenuMyActions.INSTANCE.resolveChildItems(ctx, requestParams).contains(MenuTstUiActions.INSTANCE));

    List<JMenuItem> deskCommands = MenuTstUiDesk.INSTANCE.resolveChildItems(ctx, requestParams);
    assertEquals(6, deskCommands.size());
    assertEquals(5, MenuTstUiActions.INSTANCE.resolveChildItems(ctx, requestParams).size());

    JHrefForm form = (JHrefForm) MenuTstUiDesk.CmdForm.INSTANCE.resolveHref(ctx, requestParams);
    JHrefForm formRight = (JHrefForm) MenuTstUiDesk.CmdFormRight.INSTANCE.resolveHref(ctx, requestParams);
    JHrefTable table = (JHrefTable) MenuTstUiDesk.CmdTable.INSTANCE.resolveHref(ctx, requestParams);

    assertEquals(JTarget.CONTENT.name(), form.getRequestParams().get(JRequestParams.TARGET));
    assertEquals(JTarget.RIGHT.name(), formRight.getRequestParams().get(JRequestParams.TARGET));
    assertEquals("3", table.getRequestParams().get(JRequestParams.PAGE_SIZE));
    assertEquals(JHrefTable.RowSelection.MULTI.name(),
        table.getRequestParams().get(JRequestParams.ROW_SELECTION));

    assertSame(CmdFormSubmitCreateAddRow.INSTANCE,
        FormTstUi.MenuActionbar.INSTANCE.resolveChildItems(ctx, new JRequestParams()).getFirst());
    writeFixture("home", "GET", "/ui/home", Map.of(), null, baseController.home(ctx, Map.of()));
  }

  private UUID verifyFormCreateAndSubmit(JContext ctx, DomainTstUi firstObject) throws IOException {
    JRequestParams emptyParams = new JRequestParams();
    JHrefForm formHref = (JHrefForm) MenuTstUiDesk.CmdForm.INSTANCE.resolveHref(ctx, emptyParams);
    JRequestParams createParams = new JRequestParams(formHref.getRequestParams());
    JFields createFields = FormTstUi.INSTANCE.resolveFields(ctx, createParams, new JRequestBody());
    writeFixture("form-create-fields", "POST", "/ui/form/FormTstUi/fields", createParams, new JRequestBody(),
        formController.view(ctx, new JRequestBody(), FormTstUi.INSTANCE.getName(), createParams));
    writeFixture("form-toolbar-actions", "GET", "/ui/menu/FormTstUi$MenuToolbar/actions", createParams, null,
        menuController.view(ctx, FormTstUi.MenuToolbar.INSTANCE.getName(), createParams));
    writeFixture("form-create-actionbar-actions", "GET", "/ui/menu/FormTstUi$MenuActionbar/actions", createParams,
        null, menuController.view(ctx, FormTstUi.MenuActionbar.INSTANCE.getName(), createParams));

    setInput(createFields, BasicCode.INSTANCE.getName(), DomainTstUi.CODE_PREFIX + "6");
    setInput(createFields, "title", "Created in UI test");
    setInput(createFields, "tstString", "Before submit");
    setInput(createFields, "tstInteger", "0");
    setInput(createFields, "tstBool", "false");

    JRequestBody createBody = requestBodyWithFields(createFields);
    createBody.getRequestParams().putAll(createParams);

    AtomicReference<JFormCreateRSDto> created = new AtomicReference<>();
    ctx.services().getTxUpdate().executeWithoutResult(status -> created.set(
        formController.create(ctx, createBody, FormTstUi.INSTANCE.getName(), createParams).getBody()));
    UUID oid = created.get().getOid();
    assertNotNull(oid);
    registerObject(oid.toString(), 6);
    writeFixture("form-create", "POST", "/ui/form/FormTstUi/create", createParams, createBody,
        ResponseEntity.ok(created.get()));

    SelectTstUi createdObject = new JDomainObject(oid).select(ctx, SelectTstUi.class);
    assertEquals(DomainTstUi.CODE_PREFIX + "6", createdObject.getCode());
    assertEquals("Created in UI test", createdObject.getTitle());
    assertEquals("Before submit", createdObject.getTstString());
    assertEquals(0, createdObject.getTstInteger());
    assertFalse(createdObject.isTstBool());

    JRequestParams viewParams = new JRequestParams(createParams);
    viewParams.put(JRequestParams.OID, oid.toString());
    writeFixture("form-view-fields", "POST", "/ui/form/FormTstUi/fields", viewParams, new JRequestBody(),
        formController.view(ctx, new JRequestBody(), FormTstUi.INSTANCE.getName(), viewParams));
    writeFixture("form-edit-actionbar-actions", "GET", "/ui/menu/FormTstUi$MenuActionbar/actions", viewParams,
        null, menuController.view(ctx, FormTstUi.MenuActionbar.INSTANCE.getName(), viewParams));

    JRequestParams firstObjectViewParams = new JRequestParams(createParams);
    firstObjectViewParams.put(JRequestParams.OID, firstObject.getId().toString());
    writeFixture("form-view-fields-object-1", "POST", "/ui/form/FormTstUi/fields", firstObjectViewParams,
        new JRequestBody(), formController.view(ctx, new JRequestBody(), FormTstUi.INSTANCE.getName(),
            firstObjectViewParams));
    writeFixture("form-edit-toolbar-actions", "GET", "/ui/menu/FormTstUi$MenuToolbar/actions",
        firstObjectViewParams, null,
        menuController.view(ctx, FormTstUi.MenuToolbar.INSTANCE.getName(), firstObjectViewParams));

    JFields editFields = FormTstUi.INSTANCE.resolveFields(ctx, viewParams, new JRequestBody());
    editFields.values().forEach(field -> field.getValue().getInput().addAll(field.getValue().getOriginal()));
    assertEquals("0", getOriginalValue(editFields, "tstInteger"));
    assertEquals("false", getOriginalValue(editFields, "tstBool"));
    assertSame(CmdFormSubmit.INSTANCE,
        FormTstUi.MenuActionbar.INSTANCE.resolveChildItems(ctx, viewParams).getFirst());

    setInput(editFields, "title", "Updated in UI test");
    setInput(editFields, "tstString", "After submit");
    setInput(editFields, "tstInteger", "42");
    setInput(editFields, "tstBool", "true");

    JRequestBody editBody = requestBodyWithFields(editFields);
    ctx.services().getTxUpdate().executeWithoutResult(
        status -> formController.commitFields(ctx, editBody, FormTstUi.INSTANCE.getName(), viewParams));
    writeFixture("form-commit", "POST", "/ui/form/FormTstUi/commit", viewParams, editBody,
        formController.view(ctx, new JRequestBody(), FormTstUi.INSTANCE.getName(), viewParams));

    SelectTstUi updatedObject = new JDomainObject(oid).select(ctx, SelectTstUi.class);
    assertEquals("Updated in UI test", updatedObject.getTitle());
    assertEquals("After submit", updatedObject.getTstString());
    assertEquals(42, updatedObject.getTstInteger());
    assertTrue(updatedObject.isTstBool());

    JHref navigatorHref = MenuTstUiDesk.CmdNavigator.INSTANCE.resolveHref(ctx, viewParams);
    assertNotNull(navigatorHref.getRequestParams().get(JRequestParams.OID));
    assertEquals(JTarget.TOP.name(), navigatorHref.getRequestParams().get(JRequestParams.TARGET));

    return oid;
  }

  private void verifyTableAndDelete(JContext ctx, UUID createdOid) throws IOException {
    JRequestParams emptyParams = new JRequestParams();
    JHrefTable tableHref = (JHrefTable) MenuTstUiDesk.CmdTable.INSTANCE.resolveHref(ctx, emptyParams);
    JRequestParams tableParams = new JRequestParams(tableHref.getRequestParams());
    tableParams.put(JRequestParams.TABLE, TableTstUi.INSTANCE.getName());

    writeFixture("table-columns", "POST", "/ui/table/TableTstUi/columns", tableParams, new JRequestBody(),
        tableController.columns(ctx, new JRequestBody(), TableTstUi.INSTANCE.getName(), tableParams));
    writeFixture("table-toolbar-actions", "GET", "/ui/menu/TableTstUi$MenuToolbar/actions", tableParams, null,
        menuController.view(ctx, TableTstUi.MenuToolbar.INSTANCE.getName(), tableParams));
    writeFixture("table-actionbar-actions", "GET", "/ui/menu/TableTstUi$MenuActionbar/actions", tableParams, null,
        menuController.view(ctx, TableTstUi.MenuActionbar.INSTANCE.getName(), tableParams));

    JTable.Results firstPage = tableController.values(ctx, new JRequestBody(), TableTstUi.INSTANCE.getName(),
        tableParams).getBody();
    assertEquals(6, firstPage.getTotal());
    assertEquals(3, firstPage.getViewed());
    assertEquals(3, firstPage.getRows().size());
    assertNotNull(firstPage.getCaptured());
    replacements.put(firstPage.getCaptured(), "captured-page-1");
    writeFixture("table-rows-page-1", "POST", "/ui/table/TableTstUi/rows", tableParams, new JRequestBody(),
        ResponseEntity.ok(firstPage));

    JRequestParams secondPageParams = new JRequestParams(tableParams);
    secondPageParams.put(JRequestParams.CAPTURED, firstPage.getCaptured());
    JTable.Results secondPage = tableController.values(ctx, new JRequestBody(), TableTstUi.INSTANCE.getName(),
        secondPageParams).getBody();
    assertEquals(0, secondPage.getTotal());
    assertEquals(3, secondPage.getViewed());
    assertEquals(3, secondPage.getRows().size());
    replacements.put(secondPage.getCaptured(), "captured-page-2");
    writeFixture("table-rows-page-2", "POST", "/ui/table/TableTstUi/rows", secondPageParams, new JRequestBody(),
        ResponseEntity.ok(secondPage));

    List<JRow> allRows = new ArrayList<>(firstPage.getRows());
    allRows.addAll(secondPage.getRows());

    JRow zeroAndFalseRow = allRows.stream()
        .filter(row -> (DomainTstUi.CODE_PREFIX + "1").equals(row.getValue()))
        .findFirst()
        .orElseThrow();
    assertEquals("0", zeroAndFalseRow.getColumnValues().get("tstInteger").getOriginal().getFirst().getValue());
    assertEquals("false", zeroAndFalseRow.getColumnValues().get("tstBool").getOriginal().getFirst().getValue());

    JRow disabledRow = allRows.stream()
        .filter(row -> (DomainTstUi.CODE_PREFIX + "3").equals(row.getValue()))
        .findFirst()
        .orElseThrow();
    assertTrue(disabledRow.isDisableSelection());

    SelectTstUi createdObject = new JDomainObject(createdOid).select(ctx, SelectTstUi.class);
    JRow createdRow = TableTstUi.INSTANCE.resolveRow(ctx, tableParams, new JRequestBody(), createdObject);
    JRequestBody addRowBody = requestBodyWithRow(createdRow);
    writeFixture("table-add-rows", "POST", "/ui/table/TableTstUi/addRows", tableParams, addRowBody,
        tableController.addRows(ctx, requestBodyWithRow(createdRow), TableTstUi.INSTANCE.getName(), tableParams));
    writeFixture("table-refresh-rows", "POST", "/ui/table/TableTstUi/refreshRows", tableParams, addRowBody,
        tableController.refreshRows(ctx, requestBodyWithRow(createdRow), TableTstUi.INSTANCE.getName(), tableParams));

    JRequestBody deleteBody = requestBodyWithRow(createdRow);
    ResponseEntity<List<JRow>> deletedRows = tableController.removeRows(ctx, deleteBody, TableTstUi.INSTANCE.getName(),
        tableParams);
    assertEquals(HttpStatus.OK.value(), deletedRows.getBody().getFirst().getResultStatus());
    writeFixture("table-remove-rows", "DELETE", "/ui/table/TableTstUi/removeRows", tableParams, deleteBody,
        deletedRows);

    JTable.Results afterDelete = tableController.values(ctx, new JRequestBody(), TableTstUi.INSTANCE.getName(),
        tableParams).getBody();
    assertEquals(5, afterDelete.getTotal());
    assertEquals(3, afterDelete.getRows().size());
    replacements.put(afterDelete.getCaptured(), "captured-after-delete");
    writeFixture("table-rows-after-delete", "POST", "/ui/table/TableTstUi/rows", tableParams, new JRequestBody(),
        ResponseEntity.ok(afterDelete));

    clearSession(ctx, firstPage);
    clearSession(ctx, afterDelete);
  }

  private void verifyPortalNavigatorAndTree(JContext ctx, DomainTstUi firstObject) throws IOException {
    JRequestParams requestParams = new JRequestParams(Map.of(JRequestParams.OID, firstObject.getId().toString()));

    assertEquals(2, PortalTstUi.INSTANCE.resolveRows(ctx, requestParams).size());
    writeFixture("portal-channels", "GET", "/ui/portal/PortalTstUi/channels", Map.of(), null,
        portalController.view(ctx, PortalTstUi.INSTANCE.getName(), Map.of()));

    assertSame(NaviTstUi.INSTANCE, TypeTstAllNew.INSTANCE.getNavigator());
    assertEquals(3, NaviTstUi.INSTANCE.resolveChildItems(ctx, requestParams).size());
    assertEquals(TreeTstUi.INSTANCE.getName(),
        NaviTstUi.INSTANCE.resolveSettings(ctx, requestParams).get(JSettings.EXPAND_CHILDS));
    writeFixture("navigator", "GET", "/ui/navigator", requestParams, null,
        baseController.view(ctx, requestParams));
    writeFixture("navigator-top", "GET", "/ui/navigator/top", requestParams, null,
        baseController.top(ctx, requestParams));

    JFancyTree root = baseController.expand(ctx, TreeTstUi.INSTANCE.getName(), requestParams).getBody();
    assertEquals(firstObject.getId(), root.getOid());
    assertEquals(5, root.getChilds().size());
    assertTrue(root.getChilds().stream().allMatch(node -> node.getRequestParams().containsKey("treeLeaf")));
    writeFixture("navigator-tree-root", "GET", "/ui/navigator/tree/TreeTstUi/expandWithRoot", requestParams,
        null, ResponseEntity.ok(root));

    JRequestParams leafParams = new JRequestParams(root.getChilds().getFirst().getRequestParams());
    leafParams.put(JRequestParams.OID, root.getChilds().getFirst().getOid().toString());
    JFancyTree leaf = TreeTstUi.INSTANCE.resolveTree(ctx, leafParams);
    assertTrue(leaf.getChilds().isEmpty());
    writeFixture("navigator-tree-leaf", "GET", "/ui/navigator/tree/TreeTstUi/expand", leafParams, null,
        baseController.expandByName(ctx, TreeTstUi.INSTANCE.getName(), leafParams));
  }

  private JRequestBody requestBodyWithRow(JRow row) {
    JRequestBody requestBody = new JRequestBody();
    requestBody.getSubmitRows().add(row);

    return requestBody;
  }

  private JRequestBody requestBodyWithFields(JFields fields) {
    JRequestBody requestBody = new JRequestBody();
    fields.entrySet().forEach(entry -> requestBody.getSubmitFields().put(entry.getKey(), entry.getValue()));

    return requestBody;
  }

  private void setInput(JFields fields, String key, String value) {
    fields.getRequired(key).getValue().getInput().clear();
    fields.getRequired(key).getValue().getInput().add(new JValue(value, value));
  }

  private String getOriginalValue(JFields fields, String key) {
    return fields.getRequired(key).getValue().getOriginal().getFirst().getValue();
  }

  private void registerObject(String actualId, int stableIndex) {
    replacements.put(actualId, String.format("%08d-0000-0000-0000-000000000000", stableIndex));
  }

  private void writeFixture(String name, String method, String path, Map<String, String> query,
      Object requestBody, ResponseEntity<?> response) throws IOException {
    Map<String, Object> request = new LinkedHashMap<>();
    request.put("method", method);
    request.put("path", path);
    request.put("query", query);
    request.put("body", requestBody);

    Map<String, Object> responseData = new LinkedHashMap<>();
    responseData.put("status", response.getStatusCode().value());
    responseData.put("body", response.getBody());

    Map<String, Object> fixture = new LinkedHashMap<>();
    fixture.put("request", request);
    fixture.put("response", responseData);

    String json = objectMapper.writerWithDefaultPrettyPrinter()
        .withFeatures(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS)
        .writeValueAsString(fixture);
    for (Map.Entry<String, String> replacement : replacements.entrySet()) {
      json = json.replace(replacement.getKey(), replacement.getValue());
    }
    json = json.replaceAll("(?!0000000\\d-)[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}",
        "00000000-0000-0000-0000-000000000100");
    json = json.replaceAll("(\"(?:originated|modified|deleted)\"\\s*:\\s*)\"[^\"]+\"",
        "$1\"2026-01-01T00:00:00Z\"");

    Files.createDirectories(fixturesDirectory);
    Files.writeString(fixturesDirectory.resolve(name + ".json"), json + "\n");
    assertNotNull(response.getBody());
  }

  private void clearSession(JContext ctx, JTable.Results results) {
    if (results.getCaptured() != null) {
      JQueryDomain.clearSession(ctx, JQueryDomain.Captured.parseBase64(results.getCaptured()));
    }
  }
}
