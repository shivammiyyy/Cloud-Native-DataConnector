package com.cloud_native_data_connector.mongodb_connector.controller;

import com.cloud_native_data_connector.mongodb_connector.model.DataRecord;
import com.cloud_native_data_connector.mongodb_connector.service.FetchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fetch")
public class FetchController {
    private final FetchService fetchService;

    public FetchController(FetchService fetchService) {
        this.fetchService = fetchService;
    }

    // GET /api/v1/fetch?limit=100
    @GetMapping
    public ResponseEntity<List<DataRecord>> fetchAll(@RequestParam(defaultValue = "100") int limit) {
        // For now: ignore limit and return all (but ideally implement pageable repo API)
        List<DataRecord> results = fetchService.fetchData();
        return ResponseEntity.ok(results);
    }

    // Get single record by id
    @GetMapping("/{id}")
    public ResponseEntity<DataRecord> fetchById(@PathVariable String id) {
        return fetchService.fetchData().stream()
                .filter(r -> r.getId() != null && r.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}

