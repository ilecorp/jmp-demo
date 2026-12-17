package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSCall;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdAppLogout extends JCommand {
  public final static CmdAppLogout INSTANCE = new CmdAppLogout();

  @Override
  public JSCall resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JSCall(
        "useHome",
        "jmxLogout",
        JSettings.of());
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "выход",
        "выйтиизприложения",
        "signout");
  }
}
