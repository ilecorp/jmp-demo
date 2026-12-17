package ru.ilecorp.jmp.schema.ui.table;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;
import ru.ilecorp.jmp.schema.domain.DomainTstUi;
import ru.ilecorp.jmp.schema.select.SelectTstUi;
import ru.ilecorp.jmp.schema.ui.menu.MenuTstUiDesk;

@JModelPart
public final class TableTstUi extends JTable<SelectTstUi> {
  public final static TableTstUi INSTANCE = new TableTstUi();

  @Override
  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();
    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel("Code")
        .setColumnLeftFixed()
        .setRenderComponent(JField.RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP)));
    fields.put("title", JField.builder().setLabel("Title"));
    fields.put("tstString", JField.builder().setLabel("String value"));
    fields.put("tstInteger", JField.builder().setLabel("Integer value"));
    fields.put("tstBool", JField.builder().setLabel("Boolean value"));
    fields.put("state", JField.builder().setLabel("State").setColumnRightFixed());

    return fields;
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectTstUi object) {
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicCode.INSTANCE, () -> new JInput(object.getCode()));
    columnValues.put("title", () -> new JInput(object.getTitle()));
    columnValues.put("tstString", () -> new JInput(object.getTstString()));
    columnValues.put("tstInteger", () -> new JInput(object.getTstInteger()));
    columnValues.put("tstBool", () -> new JInput(ctx, object.isTstBool()));
    columnValues.put("state", () -> new JInput(object.getState().getLabel(ctx)));

    JRow row = new JRow(object.getId(), object.getCode(), object.getTitle(), columnValues);
    row.setDisableSelection((DomainTstUi.CODE_PREFIX + "3").equals(object.getCode()));

    return row;
  }

  @JModelPart
  public static final class MenuToolbar extends JMenu {
    public final static MenuToolbar INSTANCE = new MenuToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(MenuTstUiDesk.CmdCreate.INSTANCE);
    }
  }

  @JModelPart
  public static final class MenuActionbar extends JMenu {
    public final static MenuActionbar INSTANCE = new MenuActionbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdTableRowsRemove.INSTANCE);
    }
  }
}
