package ru.demo.jmp.commons.schema.ui.form;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import ru.demo.jmp.commons.schema.relationship.RelPersonDelegates;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActiveCompanies;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersons;
import ru.demo.jmp.commons.schema.ui.inquiry.InquiryActivePersonsSearch;
import ru.demo.jmp.commons.schema.ui.table.TablePersonDesk;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JForm;
import ru.ilecorp.jmp.core.admin.JHrefForm;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JInput.JValue;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.filetype.FileTypeGeneric;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuEmpty;
import ru.ilecorp.jmp.core.schema.ui.menu.MenuTableChoiceActionBarDefault;

@JModelPart
public class FormAllTest extends JForm {
  public final static FormAllTest INSTANCE = new FormAllTest();

  private final static Map<String, List<JValue>> values = new HashMap<>();

  @Override
  public JFields resolveFields(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put("textbox", JField.builder()
        .setLabel("Textbox")
        .setRequired(true)
        .setEditable(true)
        .setDescription("Is simple description for text box")
        .setRenderComponent(JField.R.JTextbox)
        .setShowClear(true)
        .setValue((f) -> new JInput(UUID.randomUUID().toString())));

    fields.put("textboxWithLink", JField.builder()
        .setLabel("Textbox with link")
        .setRequired(true)
        .setEditable(true)
        .setDescription("Is simple description for text box")
        .setHref(new JHrefForm(INSTANCE, JTarget.RIGHT, null, null, null).setMode(JHrefForm.Mode.edit))
        .setRenderComponent(JField.R.JChoice)
        .setShowClear(true)
        .setValue((f) -> new JInput("test", "test", UUID.randomUUID())));

    fields.put("textarea", JField.builder()
        .setLabel("Textarea")
        .setRequired(true)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextarea)
        .setValue((f) -> new JInput("Its long value \n and new line")));

    fields.put("separator1", JField.builder()
        .setLabel("Options Section H1")
        .setRenderComponent(JField.R.JSectionH1));

    fields.put("listbox", JField.builder()
        .setLabel("Dropdown")
        .setRequired(true)
        .setEditable(true)
        .setDescription("Is simple Listbox")
        .setRenderComponent(JField.R.JListbox)
        .setSelectOptions(new JField.Options("Value2", new LinkedHashMap<>(Map.of(
            "Value1", "DisplayValue1",
            "Value2", "DisplayValue2")))));

    fields.put("radiobox", JField.builder()
        .setLabel("Radio")
        .setRequired(true)
        .setEditable(true)
        .setDescription("Is simple Radio")
        .setRenderComponent(JField.R.JRadiobox)
        .setSelectOptions(new JField.Options("Value1", new LinkedHashMap<>(Map.of(
            "Value1", "DisplayValue1",
            "Value2", "DisplayValue2")))));

    fields.put("checkbox", JField.builder()
        .setLabel("Check")
        .setRequired(true)
        .setEditable(true)
        .setDescription("Is simple Radio")
        .setRenderComponent(JField.R.JCheckbox)
        .setSelectOptions(new JField.Options("Value2", new LinkedHashMap<>(Map.of(
            "Value1", "DisplayValue1",
            "Value2", "DisplayValue2")))));

    fields.put("hideLabel", JField.builder()
        .setRequired(true)
        .setHideLabel(true)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput("Input without label (hideLabel=true)")));

    fields.put("separator2", JField.builder()
        .setLabel("Date Section H2")
        .setRenderComponent(JField.R.JSectionH2));

    fields.put("datetime", JField.builder()
        .setLabel("Date and time")
        .setRequired(false)
        .setEditable(true)
        .setShowClear(true)
        .setRenderComponent(JField.R.JDatetime));
    fields.put("daterange", JField.builder()
        .setLabel("Date range")
        .setRequired(false)
        .setEditable(true)
        .setShowClear(true)
        .setRenderComponent(JField.R.JDateRange));

    fields.put("dateonly", JField.builder()
        .setLabel("Date only")
        .setEditable(true)
        .setRenderComponent(JField.R.JDate));

    fields.put("timeonly", JField.builder()
        .setLabel("Time only")
        .setEditable(true)
        .setRenderComponent(JField.R.JTime));

    fields.put("separator3", JField.builder()
        .setLabel("Multi")
        .setRenderComponent(JField.R.JSectionH2));

    fields.put("textareaMulti", JField.builder()
        .setLabel("Multi textarea values")
        .setRequired(false)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextareaMulti)
        .setPlaceholder("placeholder")
        .setShowClear(true)
        .setValue((f) -> new JInput((String) null)));

    fields.put("textboxMulti", JField.builder()
        .setLabel("Multi textbox values")
        .setRequired(true)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextboxMulti)
        .setShowClear(true)
        .setValue((f) -> new JInput(new String[] { "value1", "value2", "value3" })));

    fields.put("separator5", JField.builder()
        .setLabel("Choices")
        .setRenderComponent(JField.R.JSectionH2));

    fields.put("choicesSingle", JField.builder()
        .setLabel("Choices Single")
        .setRequired(false)
        .setEditable(true)
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TablePersonDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActivePersons.INSTANCE,
            JHrefTable.RowSelection.SINGLE))
        .setShowClear(true));

    fields.put("choicesMulti", JField.builder()
        .setLabel("Choices Multi")
        .setRequired(false)
        .setEditable(true)
        .setRenderComponent(JField.R.JChoice)
        .setChoice(new JHrefTable(
            TablePersonDesk.INSTANCE,
            JTarget.TOP,
            MenuEmpty.INSTANCE,
            MenuTableChoiceActionBarDefault.INSTANCE,
            InquiryActivePersons.INSTANCE,
            JHrefTable.RowSelection.MULTI))
        .setShowClear(true)
        .setValue((f) -> new JInput(values.getOrDefault("choicesMulti", new ArrayList<>()))));

    fields.put("companyChoice", JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.company"))
        .setEditable(true)
        .setRenderComponent(JField.R.JSmartChoice)
        .putSetting(JRequestParams.INQUIRY, InquiryActiveCompanies.INSTANCE)
        .putSetting(JRequestParams.ROW_SELECTION, RowSelection.SINGLE.name())
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setValue((f) -> new JInput(values.getOrDefault("companyChoice", new ArrayList<>()))));

    fields.put("smartChoice", JField.builder()
        .setLabel(RelPersonDelegates.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JSmartChoice)
        .putSetting(JRequestParams.INQUIRY, InquiryActivePersonsSearch.INSTANCE)
        .putSetting(JRequestParams.ROW_SELECTION, RowSelection.MULTI.name())
        .setEditable(true)
        .setShowClear(true)
        .setHref(new JHrefNavigator(JTarget.TOP))
        .setValue((f) -> new JInput(values.getOrDefault("smartChoice", new ArrayList<>()))));

    fields.put(FileTypeGeneric.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.common.jmp.label.file-attachments"))
        .setRequired(false)
        .setEditable(true)
        .setRenderComponent(JField.R.JCheckinTemp)
        .putSetting(JSettings.FILE_ACCEPT,
            FileTypeGeneric.INSTANCE.getExtensions().stream()
                .collect(Collectors.joining(", "))));

    fields.put("separator4", JField.builder()
        .setLabel("Hidden Rows. See source.")
        .setRenderComponent(JField.R.JSectionH2));

    fields.put("hidden", JField.builder()
        .setLabel("Hidden")
        .setHidden(true)
        .setEditable(true)
        .setRenderComponent(JField.R.JTextbox)
        .setValue((f) -> new JInput(UUID.randomUUID().toString())));

    fields.put("separator5", JField.builder()
        .setLabel("Appendix")
        .setRenderComponent(JField.R.JSectionH2));

    fields.put("json", JField.builder()
        .setLabel("JSON")
        .setEditable(true)
        .setShowClear(true)
        .setRenderComponent(JField.R.JAceJson));

    fields.put("phone", JField.builder()
        .setLabel("Phone")
        .setEditable(true)
        .setShowClear(true)
        .setRequired(true)
        .setValidation(new JSCall("useValidation", "jmxCheckPhone"))
        .setRenderComponent(JField.R.JPhoneTextbox)
        .setValue((f) -> new JInput("74564666666")));

    return fields;
  }

  @Override
  public void doSubmit(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = requestBody.getSubmitFields();

    fields.ifMultiInputChanged("choicesMulti", input -> {
      List<JValue> sss = new ArrayList<>();

      for (JValue vvv : input) {
        sss.add(new JValue(vvv.getValue(), vvv.getDisplay(), vvv.getOid(), vvv.getCid()));
      }

      values.put("choicesMulti", sss);
    });

    fields.ifMultiInputChanged("companyChoice", input -> {
      List<JValue> sss = new ArrayList<>();

      for (JValue vvv : input) {
        sss.add(new JValue(vvv.getValue(), vvv.getDisplay(), vvv.getOid(), vvv.getCid()));
      }

      values.put("companyChoice", sss);
    });
    fields.ifMultiInputChanged("smartChoice", input -> {
      List<JValue> sss = new ArrayList<>();

      for (JValue vvv : input) {
        sss.add(new JValue(vvv.getValue(), vvv.getDisplay(), vvv.getOid(), vvv.getCid()));
      }

      values.put("smartChoice", sss);
    });
  }
}
