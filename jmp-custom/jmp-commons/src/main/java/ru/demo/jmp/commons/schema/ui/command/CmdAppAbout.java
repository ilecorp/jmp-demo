package ru.demo.jmp.commons.schema.ui.command;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdAppAbout extends JCommand {
  public final static CmdAppAbout INSTANCE = new CmdAppAbout();

  @Override
  public JSCall resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JSCall(
        "useHome",
        "jmxAbout",
        JSettings.of());
  }
}
