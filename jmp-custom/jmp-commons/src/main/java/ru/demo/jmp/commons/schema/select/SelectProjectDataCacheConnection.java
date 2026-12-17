package ru.demo.jmp.commons.schema.select;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ru.demo.jmp.commons.schema.attribute.AttrPersonRole;
import ru.ilecorp.jmp.core.annotation.JSelectAttribute;
import ru.ilecorp.jmp.core.domain.IJSelectPersonProjectConnectionDataCache;
import ru.ilecorp.jmp.core.domain.JSelectRelatedConnection;

@Getter
@Setter
@NoArgsConstructor
public class SelectProjectDataCacheConnection extends JSelectRelatedConnection<SelectProjectDataCache>
    implements IJSelectPersonProjectConnectionDataCache {
  @JSelectAttribute(AttrPersonRole.class)
  private String role;

}
