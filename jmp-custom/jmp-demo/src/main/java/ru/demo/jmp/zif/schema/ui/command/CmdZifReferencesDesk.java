package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefPortal;
import ru.ilecorp.jmp.core.admin.JPortal;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;

@JModelPart
public class CmdZifReferencesDesk extends JCommand {
  public final static CmdZifReferencesDesk INSTANCE = new CmdZifReferencesDesk();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefPortal(Portal.INSTANCE, JTarget.CONTENT);
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "zif",
        "справочники");
  }

  @JModelPart
  public static class Portal extends JPortal {
    public final static Portal INSTANCE = new Portal();

    @Override
    public List<Row> resolveRows(JContext ctx, JRequestParams requestParams) {
      return List.of(
          new Row("100%",
              new Channel("100%", CmdZifReferenceMapping.INSTANCE, CmdZifReferenceTiresBrand.INSTANCE)));
    }
  }
}
