package ru.demo.jmp.commons.schema.ui.command;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdCompanyMemberExclude extends JCommand {
  public final static CmdCompanyMemberExclude INSTANCE = new CmdCompanyMemberExclude();

  @Override
  public JSCall resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JSCall("useTable", "jmxRowsRemove", JSettings.of());
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.exclude");
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(
        JSettings.ROW_SELECTION, JHrefTable.RowSelection.MULTI.name(),
        JSettings.CONFIRM_MESSAGE, ctx.getMessage("ru.common.jmp.confirm.exclude"));
  }
}
