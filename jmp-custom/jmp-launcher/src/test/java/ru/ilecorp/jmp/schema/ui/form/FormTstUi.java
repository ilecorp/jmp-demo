package ru.ilecorp.jmp.schema.ui.form;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JModel;
import ru.ilecorp.jmp.core.admin.JPolicy;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.datatransfer.JFormCreateRSDto;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JBoolean;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JInteger;
import ru.ilecorp.jmp.core.domain.JDataTypeValue.JString;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmit;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormSubmitCreateAddRow;
import ru.ilecorp.jmp.core.schema.ui.command.CmdFormUndo;
import ru.ilecorp.jmp.core.schema.ui.command.CmdObjectFormEnableEdit;
import ru.ilecorp.jmp.schema.attribute.AttrTstBoolean;
import ru.ilecorp.jmp.schema.attribute.AttrTstInteger;
import ru.ilecorp.jmp.schema.attribute.AttrTstString;
import ru.ilecorp.jmp.schema.select.SelectTstUi;

@JModelPart
public final class FormTstUi extends JForm {
  public final static FormTstUi INSTANCE = new FormTstUi();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    SelectTstUi object = requestParams.getOptionalUUID(JRequestParams.OID)
        .map(oid -> new JDomainObject(oid).select(ctx, SelectTstUi.class))
        .orElse(null);

    JFields fields = new JFields();
    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel("Code")
        .setRequired(true)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(f -> new JInput(object == null ? null : object.getCode())));
    fields.put("title", JField.builder()
        .setLabel("Title")
        .setRequired(true)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(f -> new JInput(object == null ? null : object.getTitle())));
    fields.put("tstString", JField.builder()
        .setLabel("String value")
        .setEditable(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue(f -> new JInput(object == null ? null : object.getTstString())));
    fields.put("tstInteger", JField.builder()
        .setLabel("Integer value")
        .setEditable(true)
        .setRenderComponent(JField.R.JTextbox)
        .putSetting("type", "number")
        .setValue(f -> new JInput(object == null ? 0 : object.getTstInteger())));
    fields.put("tstBool", JField.builder()
        .setLabel("Boolean value")
        .setEditable(true)
        .setRenderComponent(JField.R.JListbox)
        .setSelectOptionsBoolean(ctx, object != null && object.isTstBool())
        .setValue(f -> new JInput(object != null && object.isTstBool())));

    return fields;
  }

  @Override
  public JFormCreateRSDto create(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JType type = JModel.getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.TYPE));
    JPolicy policy = JModel.getRequiredAdminByName(requestBody.getRequestParams().getRequiredParam(JRequestParams.POLICY));

    JDomainObject object = new JDomainObject();
    applyFields(object, requestBody.getSubmitFields());
    object.create(ctx, type, policy);

    return new JFormCreateRSDto(object);
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JDomainObject object = new JDomainObject(requestParams.getRequiredOID());
    applyFields(object, requestBody.getSubmitFields());
    object.applyChanges(ctx);
  }

  private void applyFields(JDomainObject object, JFields fields) {
    fields.singleInputAction(BasicCode.INSTANCE.getName(), input -> object.changes().setCode(input.getValue()));
    fields.singleInputAction("title", input -> object.changes().setTitle(input.getValue()));
    fields.singleInputAction("tstString",
        input -> object.changes().setAttributeValue(AttrTstString.INSTANCE, new JString(input.getValue())));
    fields.singleInputAction("tstInteger", input -> object.changes().setAttributeValue(AttrTstInteger.INSTANCE,
        input.getValue() == null || input.getValue().isBlank() ? null : new JInteger(input.getValue())));
    fields.singleInputAction("tstBool",
        input -> object.changes().setAttributeValue(AttrTstBoolean.INSTANCE, new JBoolean(input.getValue())));
  }

  @JModelPart
  public static final class MenuToolbar extends JMenu {
    public final static MenuToolbar INSTANCE = new MenuToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(CmdObjectFormEnableEdit.INSTANCE);
    }
  }

  @JModelPart
  public static final class MenuActionbar extends JMenu {
    public final static MenuActionbar INSTANCE = new MenuActionbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      if (requestParams.getOptionalUUID(JRequestParams.OID).isPresent()) {
        return List.of(CmdFormSubmit.INSTANCE, CmdFormUndo.INSTANCE);
      }

      return List.of((JCommand) CmdFormSubmitCreateAddRow.INSTANCE);
    }
  }
}
