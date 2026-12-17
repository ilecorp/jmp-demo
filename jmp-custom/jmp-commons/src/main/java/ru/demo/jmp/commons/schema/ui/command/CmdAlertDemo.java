package ru.demo.jmp.commons.schema.ui.command;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdAlertDemo extends JCommand {
  public final static CmdAlertDemo INSTANCE = new CmdAlertDemo();

  @Override
  public JSCall resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JSCall("useForm", "jmxSimpleAlert", JSettings.of("message", "This is simple alert"));
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return "Simple Alert Button";
  }

  @Override
  public String getDescription() {
    return "Show simple alert";
  }

}
