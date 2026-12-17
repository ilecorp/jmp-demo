package ru.demo.jmp.zif.schema.ui.command;

import java.util.List;

import ru.demo.jmp.zif.schema.ui.inquiry.InquiryMappingsDesk;
import ru.demo.jmp.zif.schema.ui.table.TableZifClassMapping;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;

@JModelPart
public class CmdZifReferenceMapping extends JCommand {
  public final static CmdZifReferenceMapping INSTANCE = new CmdZifReferenceMapping();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TableZifClassMapping.INSTANCE,
        JTarget.CONTENT,
        MenuToolbar.INSTANCE,
        null,
        InquiryMappingsDesk.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "zif",
        "мэппингклассов",
        "объектнаямодель");
  }

  @JModelPart
  public static class MenuToolbar extends JMenu {
    public final static MenuToolbar INSTANCE = new MenuToolbar();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          CmdZifClassMappingCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE);
    }
  }

}
