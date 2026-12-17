package ru.ilecorp.jmp.schema.ui.tree;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import ru.ilecorp.jmp.core.admin.JFancyTree;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTree;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JQueryDomain;
import ru.ilecorp.jmp.core.domain.JQueryObject;
import ru.ilecorp.jmp.core.domain.JQueryObjectResult;
import ru.ilecorp.jmp.schema.select.SelectTstUi;
import ru.ilecorp.jmp.schema.type.TypeTstAllNew;
import ru.ilecorp.jmp.schema.ui.inquiry.InquiryTstUi;
import ru.ilecorp.jmp.schema.ui.navigator.NaviTstUi;

@JModelPart
public final class TreeTstUi extends JTree {
  public final static TreeTstUi INSTANCE = new TreeTstUi();
  private static final String LEAF_PARAM = "treeLeaf";

  @Override
  public JFancyTree resolveTree(JContext ctx, JRequestParams requestParams) {
    UUID oid = requestParams.getOptionalUUID(JRequestParams.OID).orElse(null);
    SelectTstUi current = oid == null ? null : new JDomainObject(oid).select(ctx, SelectTstUi.class);

    List<JFancyTree> childs = List.of();
    if (!"true".equals(requestParams.get(LEAF_PARAM))) {
      JQueryObjectResult result = JDomainObject.query(ctx, JQueryObject.builder(Set.of(TypeTstAllNew.INSTANCE), true)
          .setWhere(InquiryTstUi.buildWhere())
          .setMapper(SelectTstUi.class)
          .setLastReleaseOnly(true)
          .build());
      result.getFirstPage();
      childs = result.getObjects().stream().map(SelectTstUi.class::cast).map(this::createLeaf).toList();
      result.getOptionalCaptured().ifPresent(captured -> JQueryDomain.clearSession(ctx,
          (JQueryDomain.Captured) captured));
    }

    return new JFancyTree(
        current == null ? "root" : "root-" + current.getId(),
        current == null ? "UI Test" : current.getCode(),
        current == null ? "UI Test" : current.getTitle(),
        oid,
        null,
        null,
        childs,
        JRequestParams.of(JRequestParams.DEFAULT_CATEGORY, NaviTstUi.CmdProperties.INSTANCE.getName()));
  }

  private JFancyTree createLeaf(SelectTstUi object) {
    return new JFancyTree(
        "leaf-" + object.getId(),
        object.getCode(),
        object.getTitle(),
        object.getId(),
        null,
        null,
        List.of(),
        JRequestParams.of(
            JRequestParams.DEFAULT_CATEGORY, NaviTstUi.CmdProperties.INSTANCE.getName(),
            LEAF_PARAM, "true"));
  }
}
