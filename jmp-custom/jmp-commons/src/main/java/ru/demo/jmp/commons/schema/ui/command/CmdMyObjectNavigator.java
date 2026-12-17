package ru.demo.jmp.commons.schema.ui.command;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefNavigator;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JSettings;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdMyObjectNavigator extends JCommand {
  public final static CmdMyObjectNavigator INSTANCE = new CmdMyObjectNavigator();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefNavigator(JTarget.TOP);
  }

  @Override
  public String resolveLabel(JContext ctx, JRequestParams requestParams) {
    return ctx.getMessage("ru.common.jmp.label.open-navigator");
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "открытьнавигатор");
  }

  @Override
  public JSettings resolveSettings(JContext ctx, JRequestParams requestParams) {
    return JSettings.of(JSettings.MY_BASE_COMMAND, "myNavigator");
  }
}
