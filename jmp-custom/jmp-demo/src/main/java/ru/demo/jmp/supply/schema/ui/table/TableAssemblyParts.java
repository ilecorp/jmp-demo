package ru.demo.jmp.supply.schema.ui.table;

import java.util.ArrayList;
import java.util.Map;

import ru.demo.jmp.supply.schema.attribute.AttrAssertPosition;
import ru.demo.jmp.supply.schema.attribute.AttrManufacturer;
import ru.demo.jmp.supply.schema.attribute.AttrSAPCode;
import ru.demo.jmp.supply.schema.select.SelectAssemblyPart;
import ru.demo.jmp.supply.schema.type.TypeAssetNode;
import ru.demo.jmp.supply.schema.type.TypeAssetPart;
import ru.ilecorp.jmp.core.admin.JField;
import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JInput;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JRowValues;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.admin.JType;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullCode;
import ru.ilecorp.jmp.core.schema.basic.BasicFullTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;

@JModelPart
public class TableAssemblyParts extends JTable<SelectAssemblyPart.JSEConnection> {
  public final static TableAssemblyParts INSTANCE = new TableAssemblyParts();

  private final static Map<JType, String> TYPE_MAPPING = Map.of(TypeAssetNode.INSTANCE, "Сборка",
      TypeAssetPart.INSTANCE, "Узел");

  @Override
  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(BasicType.INSTANCE, JField.builder()
        .setLabel(BasicType.INSTANCE.getLabel(ctx))
        .setColumnWidth(100)
        .setEditable(false));

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setColumnWidth(150)
        .setRenderComponent(JField.RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP)));

    fields.put("ForPDFLink", JField.builder()
        .setLabel("PDF")
        .setEditable(false)
        .setColumnWidth(70)
        .setRenderComponent(JField.RCell.JDragAndDrop));

    fields.put(AttrAssertPosition.INSTANCE, JField.builder()
        .setLabel(AttrAssertPosition.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(AttrManufacturer.INSTANCE, JField.builder()
        .setLabel(AttrManufacturer.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicFullCode.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.CodeOfManufacturer"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(AttrSAPCode.INSTANCE, JField.builder()
        .setLabel(AttrSAPCode.INSTANCE.getLabel(ctx))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    fields.put(BasicFullTitle.INSTANCE, JField.builder()
        .setLabel(ctx.getMessage("ru.supply.Label.FullTitle"))
        .setEditable(true)
        .setRequired(false)
        .setRenderComponent(JField.R.JTextbox));

    return fields;
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody,
      SelectAssemblyPart.JSEConnection jsl) {

    SelectAssemblyPart jslRelated = jsl.getRelated();

    JRowValues columnValues = new JRowValues();

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jslRelated.getCode()));
    columnValues.put(BasicType.INSTANCE,
        () -> new JInput(TYPE_MAPPING.getOrDefault(jslRelated.getType(), "#неизвестный")));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jslRelated.getTitle()));
    columnValues.put(AttrAssertPosition.INSTANCE, () -> new JInput(jslRelated.getPosition()));
    columnValues.put(AttrManufacturer.INSTANCE, () -> new JInput(jslRelated.getManufacturer()));
    columnValues.put(BasicFullCode.INSTANCE, () -> new JInput(jslRelated.getCodeOfManufacturer()));
    columnValues.put(AttrSAPCode.INSTANCE, () -> new JInput(jslRelated.getSapCode()));
    columnValues.put(BasicFullTitle.INSTANCE, () -> new JInput(jslRelated.getFullTitle()));

    return new JRow(
        jslRelated.getId(),
        jsl.getId(),
        jslRelated.getCode(),
        jslRelated.getTitle(),
        jslRelated.getConnections().isEmpty() ? new ArrayList<>()
            : jslRelated.getConnections().stream().map(c -> this.resolveRow(ctx, requestParams, requestBody, c))
                .toList(),
        columnValues);
  }

  @Override
  public JRow refreshRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, JRow row) {
    SelectAssemblyPart o = new JDomainObject(row.getOid()).select(ctx, SelectAssemblyPart.class);

    SelectAssemblyPart.JSEConnection jsl = new SelectAssemblyPart.JSEConnection();
    jsl.setRelated(o);
    jsl.setId(row.getCid());
    return resolveRow(ctx, requestParams, requestBody, jsl);
  }
}
