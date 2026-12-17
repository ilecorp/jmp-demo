package ru.demo.jmp.commons.schema.ui.command;

import ru.demo.jmp.commons.schema.ui.inquiry.InquiryBusinessUnitChilds;
import ru.demo.jmp.commons.schema.ui.menu.MenuBusinessUnitChildsActions;
import ru.demo.jmp.commons.schema.ui.table.TableCompanyUnitsCategory;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JHrefTable.RowSelection;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdBusinessUnitChilds extends JCommand {
  public final static CmdBusinessUnitChilds INSTANCE = new CmdBusinessUnitChilds();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(TableCompanyUnitsCategory.INSTANCE, JTarget.CONTENT, MenuBusinessUnitChildsActions.INSTANCE,
        null, InquiryBusinessUnitChilds.INSTANCE, RowSelection.MULTI);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.business-units");
  }
}