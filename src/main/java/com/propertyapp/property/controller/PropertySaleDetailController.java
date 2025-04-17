package com.propertyapp.property.controller;

import com.propertyapp.property.dto.PropertySaleDetailDTO;
import com.propertyapp.property.serviceinterfc.PropertySaleDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/property-sale")
public class PropertySaleDetailController {

    @Autowired
    private PropertySaleDetailService service;
    @PostMapping
    public ResponseEntity<PropertySaleDetailDTO> create(@RequestBody PropertySaleDetailDTO dto) {
        return ResponseEntity.ok(service.createSaleDetail(dto));
    }


    @GetMapping("/{id}")
    public ResponseEntity<PropertySaleDetailDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getSaleDetailById(id));
    }

    @GetMapping
    public ResponseEntity<List<PropertySaleDetailDTO>> getAll() {
        return ResponseEntity.ok(service.getAllSaleDetails());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertySaleDetailDTO> update(@PathVariable String id, @RequestBody PropertySaleDetailDTO dto) {
        return ResponseEntity.ok(service.updateSaleDetail(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id) {
        service.deleteSaleDetail(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
