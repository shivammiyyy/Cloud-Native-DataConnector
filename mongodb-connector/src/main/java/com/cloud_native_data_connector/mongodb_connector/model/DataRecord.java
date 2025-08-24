package com.cloud_native_data_connector.mongodb_connector.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Data
@Document(collection = "sample_data")
public class DataRecord {
    @Id
    private String id;
    private String name;
    private String value;
    @Field("updated_at") private Instant updatedAt;
}
