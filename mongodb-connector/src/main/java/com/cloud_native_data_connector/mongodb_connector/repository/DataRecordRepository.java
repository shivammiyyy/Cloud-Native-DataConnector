package com.cloud_native_data_connector.mongodb_connector.repository;


import com.cloud_native_data_connector.mongodb_connector.model.DataRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataRecordRepository extends MongoRepository<DataRecord, String> {
    // Additional query methods if needed
}

