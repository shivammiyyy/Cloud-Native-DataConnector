package com.cloud_native_data_connector.mysql_connector.service;


import com.cloud_native_data_connector.mysql_connector.model.DataRecord;
import com.cloud_native_data_connector.mysql_connector.repository.SampleDataRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FetchService {
    private final SampleDataRepository repository;

    public FetchService(SampleDataRepository repository) {
        this.repository = repository;
    }

    public List<DataRecord> fetchData() {
        return repository.findAll();
    }
}

