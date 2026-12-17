package ru.demo.jmp.commons.schema.ui.command;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryProjectContracts;
import ru.demo.jmp.commons.schema.ui.menu.MenuProjectContractsActions;
import ru.demo.jmp.commons.schema.ui.table.TableProjectContracts;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdProjectContracts extends JCommand {
  public final static CmdProjectContracts INSTANCE = new CmdProjectContracts();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(TableProjectContracts.INSTANCE, JTarget.CONTENT, MenuProjectContractsActions.INSTANCE,
        null, InquiryProjectContracts.INSTANCE, RowSelection.MULTI);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.contracts");
  }
}
