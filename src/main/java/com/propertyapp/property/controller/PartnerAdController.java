package com.propertyapp.property.controller;

import com.propertyapp.property.dto.PartnerAdDTO;
import com.propertyapp.property.serviceinterfc.PartnerAdService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/api/partner-ads")
public class PartnerAdController {

    @Autowired
    private PartnerAdService adService;

    @PostMapping
    public ResponseEntity<PartnerAdDTO> create(@Valid @RequestBody PartnerAdDTO dto) {
        try {
            PartnerAdDTO createdAd = adService.createAd(dto);
            return ResponseEntity.status(CREATED).body(createdAd);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(BAD_REQUEST, e.getMessage());
        } catch (Exception e) {
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Failed to create ad");
        }
    }

    @GetMapping
    public ResponseEntity<List<PartnerAdDTO>> getAll() {
        try {
            return ResponseEntity.ok(adService.getAllAds());
        } catch (Exception e) {
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Failed to fetch ads");
        }
    }

    @GetMapping("/approved")
    public ResponseEntity<List<PartnerAdDTO>> getApproved() {
        try {
            return ResponseEntity.ok(adService.getApprovedAds());
        } catch (Exception e) {
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Failed to fetch approved ads");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartnerAdDTO> update(@PathVariable String id, @Valid @RequestBody PartnerAdDTO dto) {
        try {
            PartnerAdDTO updatedAd = adService.updateAd(id, dto);
            return ResponseEntity.ok(updatedAd);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(NOT_FOUND, "Ad not found with id: " + id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(BAD_REQUEST, e.getMessage());
        } catch (Exception e) {
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Failed to update ad");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        try {
            adService.deleteAd(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(NOT_FOUND, "Ad not found with id: " + id);
        } catch (Exception e) {
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Failed to delete ad");
        }
    }
}
