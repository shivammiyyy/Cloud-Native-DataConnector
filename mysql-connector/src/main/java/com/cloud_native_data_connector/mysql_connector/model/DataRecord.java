package com.cloud_native_data_connector.mysql_connector.model;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DataRecord {
    private Integer id;
    private String name;
    private String value;
    private LocalDateTime updatedAt;
}