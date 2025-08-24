package com.cloud_native_data_connector.mysql_connector.repository;


import com.cloud_native_data_connector.mysql_connector.model.DataRecord;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class SampleDataRepository {
    private final JdbcTemplate jdbcTemplate;

    public SampleDataRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<DataRecord> rowMapper = (rs, rowNum) -> {
        DataRecord record = new DataRecord();
        record.setId(rs.getInt("id"));
        record.setName(rs.getString("name"));
        record.setValue(rs.getString("value"));
        Timestamp ts = rs.getTimestamp("updated_at");
        if (ts != null) {
            record.setUpdatedAt(ts.toLocalDateTime());
        }
        return record;
    };

    public List<DataRecord> findAll() {
        String sql = "SELECT id, name, value, updated_at FROM sample_data";
        return jdbcTemplate.query(sql, rowMapper);
    }
}


