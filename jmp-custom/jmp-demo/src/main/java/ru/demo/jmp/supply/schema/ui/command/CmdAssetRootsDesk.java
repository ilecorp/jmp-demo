package ru.demo.jmp.supply.schema.ui.command;

import java.util.List;
import java.util.Set;

import ru.demo.jmp.supply.schema.type.TypeAssetRoot;
import ru.demo.jmp.supply.schema.ui.table.TableModelDesk2;
import ru.ilecorp.jmp.core.admin.JCommand;
import ru.ilecorp.jmp.core.admin.JHref;
import ru.ilecorp.jmp.core.admin.JHrefTable;
import ru.ilecorp.jmp.core.admin.JInquiry;
import ru.ilecorp.jmp.core.admin.JMenu;
import ru.ilecorp.jmp.core.admin.JMenuItem;
import ru.ilecorp.jmp.core.admin.JRequestBody;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTarget;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.core.schema.ui.command.CmdTableRowsRemove;

@JModelPart
public class CmdAssetRootsDesk extends JCommand {
  public final static CmdAssetRootsDesk INSTANCE = new CmdAssetRootsDesk();

  @Override
  public JHref resolveHref(JContext ctx, JRequestParams requestParams) {
    return new JHrefTable(
        TableModelDesk2.INSTANCE,
        JTarget.CONTENT,
        CmdAssetRootsDesk.MenuActions.INSTANCE,
        null,
        CmdAssetRootsDesk.InquiryAssetRoots.INSTANCE,
        JHrefTable.RowSelection.MULTI);
  }

  @Override
  protected List<String> defineHashTags() {
    return List.of(
        "грк",
        "бддокументов",
        "оборудование");
  }

  @JModelPart
  public static class MenuActions extends JMenu {
    public final static MenuActions INSTANCE = new MenuActions();

    @Override
    public List<JMenuItem> resolveChildItems(JContext ctx, JRequestParams requestParams) {
      return List.of(
          CmdAssetRootCreate.INSTANCE,
          CmdTableRowsRemove.INSTANCE);
    }
  }

  @JModelPart
  public static class InquiryAssetRoots extends JInquiry {
    public final static InquiryAssetRoots INSTANCE = new InquiryAssetRoots();

    @Override
    public JQueryObjectResult resolveQueryResult(JContext ctx, JRequestParams requestParams, JRequestBody requestBody) {
      JQueryObject objectQuery = JQueryObject.builder(Set.of(TypeAssetRoot.INSTANCE), true)
          .setByRequestMap(requestParams)
          .setMapper(getJSLByTable(requestParams))
          .build();

      return JDomainObject.query(ctx, objectQuery);
    }
  }

}
