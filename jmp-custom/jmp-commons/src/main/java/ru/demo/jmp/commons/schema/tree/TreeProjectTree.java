package ru.demo.jmp.commons.schema.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import ru.demo.jmp.commons.schema.relationship.RelMember;
import ru.demo.jmp.commons.schema.relationship.RelProjectCompany;
import ru.ilecorp.jmp.core.admin.JDirection;
import ru.ilecorp.jmp.core.admin.JFancyTree;
import ru.ilecorp.jmp.core.admin.JRequestParams;
import ru.ilecorp.jmp.core.admin.JTree;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.domain.JDomainObject;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;
import ru.ilecorp.jmp.core.schema.select.expand.SelectExpandFancyTree;

@JModelPart
public class TreeProjectTree extends JTree {
  public final static TreeProjectTree INSTANCE = new TreeProjectTree();

  public JFancyTree resolveTree(JContext ctx, JRequestParams requestParams) {
    JDomainObject domainObject = new JDomainObject(requestParams.getRequiredOID());
    SelectExpandFancyTree tree = domainObject.expandWithRoot(
        ctx,
        Set.of(RelProjectCompany.INSTANCE, RelMember.INSTANCE),
        Set.of(),
        JDirection.TO,
        0,
        SelectExpandFancyTree.class,
        null, null,
        0);

    return new JFancyTree(
        tree.getId().toString(),
        tree.getCode(),
        tree.getDisplay(),
        tree.getId(),
        null,
        null,
        convert(tree.getConnections(), new ArrayList<>()),
        new JRequestParams());
  }

  private List<JFancyTree> convert(List<SelectExpandFancyTree.Connection> connections, List<JFancyTree> result) {
    for (JSelectRelatedConnection<SelectExpandFancyTree> connection : connections) {
      JFancyTree fancyTreeDefault = new JFancyTree(
          connection.getRelated().getId().toString(),
          connection.getRelated().getCode(),
          connection.getRelated().getDisplay(),
          connection.getRelated().getId(),
          connection.getId(),
          null,
          new ArrayList<>(),
          new JRequestParams());

      result.add(fancyTreeDefault);

      if (!connection.getRelated().getConnections().isEmpty()) {
        convert(connection.getRelated().getConnections(), fancyTreeDefault.getChilds());
      }
    }

    return result;
  }
}
