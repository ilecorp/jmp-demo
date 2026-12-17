package ru.demo.jmp.commons.schema.tree;

import java.util.Set;

import ru.demo.jmp.commons.schema.relationship.RelCompanyUnits;
import ru.demo.jmp.commons.schema.type.TypeCompany;
import ru.demo.jmp.commons.schema.ui.command.CmdBusinessUnitChilds;
import ru.demo.jmp.commons.schema.ui.navigator.NaviCompany;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JFancyTree;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTree;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.schema.select.expand.SelectExpandFancyTree;

@JModelPart
public class TreeBusinessUnits extends JTree {
  public final static TreeBusinessUnits INSTANCE = new TreeBusinessUnits();

  @Override
  public JFancyTree resolveTree(JContext ctx, JRequestParams requestParams) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());
    SelectExpandFancyTree tree = domainObject.expandWithRoot(
        ctx,
        Set.of(RelCompanyUnits.INSTANCE),
        Set.of(),
        JDirection.TO,
        1,
        SelectExpandFancyTree.class,
        null, null,
        0);

    tree.sortConnectionsBy(conn -> conn.getRelated().getDisplay());

    return tree.getFancyTree(
        e -> e.getId().toString(),
        SelectExpandFancyTree::getCode,
        SelectExpandFancyTree::getDisplay,
        SelectExpandFancyTree::getId,
        e -> null,
        e -> JRequestParams.of(JRequestParams.DEFAULT_CATEGORY,
            TypeCompany.INSTANCE.equals(e.getType())
                ? NaviCompany.CmdPropertiesCategory.INSTANCE.getName()
                : CmdBusinessUnitChilds.INSTANCE.getName()));
  }
}
