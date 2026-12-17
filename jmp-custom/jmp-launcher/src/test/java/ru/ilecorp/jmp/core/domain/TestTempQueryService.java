package ru.ilecorp.jmp.core.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import ru.ilecorp.jmp.TstBaseApp;
import ru.ilecorp.jmp.core.config.JAppProperties;

public class TestTempQueryService extends TstBaseApp {

  private static final String TEMP_QUERY_TABLE = JDbSchema.Table.temporary_query.name();
  private static final String SESSION_ID_COLUMN = JDbSchema.TempQuery.session_id.name();
  private static final String DATA_ID_COLUMN = JDbSchema.TempQuery.data_id.name();
  private static final String ORIGINATED_COLUMN = JDbSchema.TempQuery.originated.name();

  @Autowired
  private JTempQueryService tempQueryService;

  @Autowired
  private JAppProperties appProperties;

  @Autowired
  private JdbcTemplate jdbcTemplate;

  @Test
  void clearTempQueryByBatches() {
    UUID oldSessionId = UUID.randomUUID();
    UUID freshSessionId = UUID.randomUUID();
    Instant before = Instant.now().minus(appProperties.getCommon().getTempQueryTtl());

    try {
      jdbcTemplate.update("""
          insert into %s (%s, %s, %s)
          select ?, gen_random_uuid(), ?
          from generate_series(1, 10001)
          """.formatted(TEMP_QUERY_TABLE, SESSION_ID_COLUMN, DATA_ID_COLUMN, ORIGINATED_COLUMN),
          oldSessionId, Timestamp.from(before.minusSeconds(1)));
      jdbcTemplate.update("""
          insert into %s (%s, %s, %s)
          values (?, ?, ?)
          """.formatted(TEMP_QUERY_TABLE, SESSION_ID_COLUMN, DATA_ID_COLUMN, ORIGINATED_COLUMN),
          freshSessionId, UUID.randomUUID(), Timestamp.from(Instant.now()));

      tempQueryService.clear();

      assertEquals(0, countBySession(oldSessionId));
      assertEquals(1, countBySession(freshSessionId));
    } finally {
      jdbcTemplate.update(
          "delete from %s where %s in (?, ?)".formatted(TEMP_QUERY_TABLE, SESSION_ID_COLUMN),
          oldSessionId, freshSessionId);
    }
  }

  private int countBySession(UUID sessionId) {
    Integer count = jdbcTemplate.queryForObject(
        "select count(*) from %s where %s = ?".formatted(TEMP_QUERY_TABLE, SESSION_ID_COLUMN),
        Integer.class,
        sessionId);
    return count == null ? 0 : count;
  }
}
