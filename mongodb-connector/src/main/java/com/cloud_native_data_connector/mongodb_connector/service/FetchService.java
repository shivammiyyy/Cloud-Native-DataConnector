package com.cloud_native_data_connector.mongodb_connector.service;


import com.cloud_native_data_connector.mongodb_connector.model.DataRecord;
import com.cloud_native_data_connector.mongodb_connector.repository.DataRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FetchService {

    private final DataRecordRepository repository;

    public FetchService(DataRecordRepository repository) {
        this.repository = repository;
    }

    public List<DataRecord> fetchData() {
        // In production, add pagination or streaming for large collections
        return repository.findAll();
    }
}

