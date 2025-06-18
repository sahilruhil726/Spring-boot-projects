package com.propertyapp.property.controller;

import com.propertyapp.property.dto.PropertySaleDetailDTO;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.serviceinterfc.PropertySaleDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/property-sale")
public class PropertySaleDetailController {

    @Autowired
    private PropertySaleDetailService saleDetailService;

    @Autowired
    private PropertyRepository propertyRepository;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody PropertySaleDetailDTO dto) {
        try {
            PropertySaleDetailDTO created = saleDetailService.createSaleDetail(dto);
            return ResponseEntity.ok(created);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("error", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Collections.singletonMap("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", "Failed to create property sale detail."));
        }
    }

    @GetMapping("/{propertyId}")
    public ResponseEntity<?> getByPropertyId(@PathVariable String propertyId) {
        try {
            Optional<Property> propertyOpt = propertyRepository.findById(propertyId);
            if (!propertyOpt.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("error", "Property not found with ID: " + propertyId));
            }

            Property property = propertyOpt.get();
            Optional<PropertySaleDetailDTO> saleDetailOpt = saleDetailService.getSaleDetailByPropertyId(propertyId);

            if (saleDetailOpt.isPresent()) {
                Map<String, Object> response = prepareSoldPropertyResponse(property, saleDetailOpt.get());
                return ResponseEntity.ok(response);
            } else {
                Map<String, Object> response = prepareUnsoldPropertyResponse(property);
                return ResponseEntity.ok(response);
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", "Failed to fetch property sale detail."));
        }
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<Property> allProperties = propertyRepository.findAll();
            List<Map<String, Object>> finalResponseList = new ArrayList<>();

            for (Property property : allProperties) {
                Optional<PropertySaleDetailDTO> saleDetailOpt = saleDetailService.getSaleDetailByPropertyId(property.getId());

                if (saleDetailOpt.isPresent()) {
                    finalResponseList.add(prepareSoldPropertyResponse(property, saleDetailOpt.get()));
                } else {
                    finalResponseList.add(prepareUnsoldPropertyResponse(property));
                }
            }

            return ResponseEntity.ok(finalResponseList);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", "Failed to fetch property sale details."));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody PropertySaleDetailDTO dto) {
        try {
            PropertySaleDetailDTO updated = saleDetailService.updateSaleDetail(id, dto);
            return ResponseEntity.ok(updated);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("error", "Property sale detail not found with ID: " + id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", "Failed to update property sale detail."));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        try {
            saleDetailService.deleteSaleDetail(id);
            return ResponseEntity.ok(Collections.singletonMap("message", "Deleted successfully"));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("error", "Property sale detail not found with ID: " + id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", "Failed to delete property sale detail."));
        }
    }

    private Map<String, Object> prepareSoldPropertyResponse(Property property, PropertySaleDetailDTO saleDetail) {
        Map<String, Object> response = new HashMap<>();

        response.put("propertyDetails", property);
        response.put("status", "Property is sold");

        Map<String, Object> buyerDetails = new HashMap<>();
        buyerDetails.put("username", saleDetail.getUsername());
        buyerDetails.put("contactNumber", saleDetail.getContactNumber());
        buyerDetails.put("email", saleDetail.getEmail());

        response.put("buyerDetails", buyerDetails);

        Map<String, Object> sellerDetails = new HashMap<>();
        sellerDetails.put("agentId", saleDetail.getUserId());

        response.put("sellerDetails", sellerDetails);

        return response;
    }

    private Map<String, Object> prepareUnsoldPropertyResponse(Property property) {
        Map<String, Object> response = new HashMap<>();
        response.put("propertyDetails", property);
        response.put("status", "Property is not sold yet");
        return response;
    }
}
