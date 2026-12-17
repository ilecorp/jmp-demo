package ru.demo.jmp.commons.schema.ui.portal;

import java.util.List;

import ru.demo.jmp.commons.schema.ui.command.CmdPortalTst1;
import ru.demo.jmp.commons.schema.ui.command.CmdPortalTst2;
import ru.demo.jmp.commons.schema.ui.command.CmdPortalTst3;
import ru.demo.jmp.commons.schema.ui.command.CmdPortalTst4;
import ru.demo.jmp.commons.schema.ui.command.CmdPortalTst5;
import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class APRMyPortalTst extends JPortal {
  public final static APRMyPortalTst INSTANCE = new APRMyPortalTst();

  public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
    return List.of(
        new Row("50%",
            new Channel("50%", CmdPortalTst1.INSTANCE, CmdPortalTst2.INSTANCE),
            new Channel("50%", CmdPortalTst4.INSTANCE, CmdPortalTst5.INSTANCE)),
        new Row("50%",
            new Channel("100%", CmdPortalTst3.INSTANCE)));
  }
}
