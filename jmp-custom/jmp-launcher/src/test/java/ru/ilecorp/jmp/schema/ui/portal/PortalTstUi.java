package ru.ilecorp.jmp.schema.ui.portal;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.schema.ui.menu.MenuTstUiDesk;

@JModelPart
public final class PortalTstUi extends JPortal {
  public final static PortalTstUi INSTANCE = new PortalTstUi();

  @Override
  public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
    return List.of(
        new Row("50%", new Channel("100%", MenuTstUiDesk.CmdTable.INSTANCE)),
        new Row("50%", new Channel("100%", MenuTstUiDesk.CmdForm.INSTANCE)));
  }
}
