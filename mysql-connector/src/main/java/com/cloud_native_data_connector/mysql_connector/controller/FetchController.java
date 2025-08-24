package com.cloud_native_data_connector.mysql_connector.controller;


import com.cloud_native_data_connector.mysql_connector.model.DataRecord;
import com.cloud_native_data_connector.mysql_connector.service.FetchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fetch")
public class FetchController {
    private final FetchService fetchService;

    public FetchController(FetchService fetchService) {
        this.fetchService = fetchService;
    }

    // Endpoint for the gateway to fetch all data (idempotent, can accept params later)
    @GetMapping
    public List<DataRecord> fetchAll() {
        return fetchService.fetchData();
    }

    // Health check endpoint
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}

