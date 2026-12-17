package ru.demo.jmp.commons.schema.ui.table;

import ru.ilecorp.jmp.core.admin.JFields;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JRow;
import ru.ilecorp.jmp.core.admin.JTable;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class TableProjectTaskDesk extends JTable {
  public final static TableProjectTaskDesk INSTANCE = new TableProjectTaskDesk();

  public JFields resolveColumns(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
    return new JFields();
  }

  @Override
  public JRow resolveRow(JContext ctx, JRequestParams requestParams, JRequestBody requestBody, Object o) {
    return new JRow();
  }
}
