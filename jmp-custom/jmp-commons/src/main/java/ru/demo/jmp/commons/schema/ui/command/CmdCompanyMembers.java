package ru.demo.jmp.commons.schema.ui.command;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryCompanyMembers;
import ru.demo.jmp.commons.schema.ui.menu.MenuCompanyMembersActions;
import ru.demo.jmp.commons.schema.ui.table.TableCompanyMembers;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdCompanyMembers extends JCommand {
  public final static CmdCompanyMembers INSTANCE = new CmdCompanyMembers();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(TableCompanyMembers.INSTANCE, JTarget.CONTENT, MenuCompanyMembersActions.INSTANCE,
        null, InquiryCompanyMembers.INSTANCE, RowSelection.MULTI);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.users");
  }
}
