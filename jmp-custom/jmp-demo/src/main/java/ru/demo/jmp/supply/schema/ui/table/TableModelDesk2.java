package ru.demo.jmp.supply.schema.ui.table;

import java.util.Comparator;

import lombok.extern.slf4j.Slf4j;

import ru.demo.jmp.commons.schema.select.SelectMySearch;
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
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.basic.BasicCode;
import ru.ilecorp.jmp.core.schema.basic.BasicDescription;
import ru.ilecorp.jmp.core.schema.basic.BasicOriginated;
import ru.ilecorp.jmp.core.schema.basic.BasicTitle;
import ru.ilecorp.jmp.core.schema.basic.BasicType;
import ru.ilecorp.jmp.core.schema.select.expand.SelectExpandFancyTree;

@Slf4j

@JModelPart
public class TableModelDesk2 extends JTable<SelectMySearch> {
  public final static TableModelDesk2 INSTANCE = new TableModelDesk2();

  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    JFields fields = new JFields();

    fields.put(BasicCode.INSTANCE, JField.builder()
        .setLabel(BasicCode.INSTANCE.getLabel(ctx))
        .setEditable(false)
        .setRenderComponent(JField.RCell.JLink)
        .setHref(new JHrefNavigator(JTarget.TOP)));

    fields.put(BasicTitle.INSTANCE, JField.builder()
        .setLabel(BasicTitle.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(BasicDescription.INSTANCE, JField.builder()
        .setLabel(BasicDescription.INSTANCE.getLabel(ctx))
        .setEditable(false));

    fields.put(BasicOriginated.INSTANCE, JField.builder()
        .setLabel(BasicOriginated.INSTANCE.getLabel(ctx))
        .setRenderComponent(JField.R.JDatetime)
        .setColumnWidth(300)
        .setEditable(false));

    return fields;
  }

  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, SelectMySearch jsl) {
    JRowValues columnValues = new JRowValues();
    columnValues.put(BasicType.INSTANCE, () -> new JInput(jsl.getType().getLabel(ctx)));

    columnValues.put(BasicCode.INSTANCE, () -> new JInput(jsl.getCode()));
    columnValues.put(BasicTitle.INSTANCE, () -> new JInput(jsl.getTitle()));
    columnValues.put(BasicDescription.INSTANCE, () -> new JInput(jsl.getDescription()));
    columnValues.put(BasicOriginated.INSTANCE, () -> new JInput(jsl.getOriginated().toString()));

    return new JRow(
        jsl.getId(),
        jsl.getCode(),
        jsl.getTitle(),
        columnValues);
  }

  private void modelTreeDelete(JContext ctx, SelectExpandFancyTree.Connection connection) {
    connection.getRelated().getConnections().sort(Comparator.comparing(c -> {
      return ((SelectExpandFancyTree.Connection) c).getRelated().getRelease();
    }).reversed());

    for (SelectExpandFancyTree.Connection childConnection : connection.getRelated().getConnections()) {
      modelTreeDelete(ctx, childConnection);
    }

    log.info("Delete process: {}, {}", connection.getRelated().getCode(), connection.getRelated().getTitle());
    new JDomainObject(connection.getRelated().getId()).deleteForce(ctx);
  }
}
