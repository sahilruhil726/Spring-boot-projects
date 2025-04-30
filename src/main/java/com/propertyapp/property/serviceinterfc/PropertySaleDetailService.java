package com.propertyapp.property.serviceinterfc;

import com.propertyapp.property.dto.PropertySaleDetailDTO;

import java.util.List;
import java.util.Optional;

public interface PropertySaleDetailService {
    PropertySaleDetailDTO createSaleDetail(PropertySaleDetailDTO dto);
    PropertySaleDetailDTO getSaleDetailById(String id);
    List<PropertySaleDetailDTO> getAllSaleDetails();
    PropertySaleDetailDTO updateSaleDetail(String id, PropertySaleDetailDTO dto);
    void deleteSaleDetail(String id);
	Optional<PropertySaleDetailDTO> getSaleDetailByPropertyId(String propertyId);
}
