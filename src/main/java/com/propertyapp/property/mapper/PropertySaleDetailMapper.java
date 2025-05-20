package com.propertyapp.property.mapper;

import com.propertyapp.property.dto.PropertySaleDetailDTO;
import com.propertyapp.property.entity.PropertySaleDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")  
public interface PropertySaleDetailMapper {

	
    @Mapping(source = "userId", target = "userId")
    @Mapping(target = "propertyName", expression = "java(getPropertyName(entity))")
    PropertySaleDetailDTO toDTO(PropertySaleDetail entity);
    
    default String getPropertyName(PropertySaleDetail entity) {
        if (entity == null || entity.getProperty() == null) {
            return null;
        }
        return entity.getProperty().getPropertyName();
    }

    
    @Mapping(target = "property", ignore = true)
    PropertySaleDetail toEntity(PropertySaleDetailDTO dto);

    List<PropertySaleDetailDTO> toDTOList(List<PropertySaleDetail> entityList);

    List<PropertySaleDetail> toEntityList(List<PropertySaleDetailDTO> dtoList);
    
    
}
//import com.propertyapp.property.dto.PropertySaleDetailDTO;
//import com.propertyapp.property.entity.PropertySaleDetail;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.Mappings;
//
//import java.util.List;
//
//@Mapper(componentModel = "spring")
//public interface PropertySaleDetailMapper {
//
//    @Mappings({
//        @Mapping(source = "userId", target = "userId"),
//        @Mapping(source = "buyerId", target = "buyerId"),
//        @Mapping(source = "referralApplied", target = "referralApplied"),
//        @Mapping(source = "referralDiscountAmount", target = "referralDiscountAmount"),
//        @Mapping(source = "finalPriceAfterDiscount", target = "finalPriceAfterDiscount"),
//        @Mapping(target = "propertyName", expression = "java(getPropertyName(entity))"),
//        @Mapping(target = "propertyId", expression = "java(getPropertyId(entity))"), // ✅ Add this
//        @Mapping(target = "referredById", expression = "java(getReferredById(entity))") // ✅ Add this
//    })
//    PropertySaleDetailDTO toDTO(PropertySaleDetail entity);
//
//    @Mappings({
//        @Mapping(target = "property", ignore = true), // Will be set manually in service
//        @Mapping(source = "userId", target = "userId"),
//        @Mapping(source = "buyerId", target = "buyerId"),
//        @Mapping(source = "referralApplied", target = "referralApplied"),
//        @Mapping(source = "referralDiscountAmount", target = "referralDiscountAmount"),
//        @Mapping(source = "finalPriceAfterDiscount", target = "finalPriceAfterDiscount"),
//        @Mapping(target = "referredBy", ignore = true) // Will be handled in service if needed
//    })
//    PropertySaleDetail toEntity(PropertySaleDetailDTO dto);
//
//    default String getPropertyName(PropertySaleDetail entity) {
//        return (entity != null && entity.getProperty() != null)
//                ? entity.getProperty().getPropertyName()
//                : null;
//    }
//
//    default String getPropertyId(PropertySaleDetail entity) {
//        return (entity != null && entity.getProperty() != null)
//                ? entity.getProperty().getId()
//                : null;
//    }
//
//    default String getReferredById(PropertySaleDetail entity) {
//        return (entity != null && entity.getReferredBy() != null)
//                ? entity.getReferredBy().getId()
//                : null;
//    }
//
//    List<PropertySaleDetailDTO> toDTOList(List<PropertySaleDetail> entityList);
//    List<PropertySaleDetail> toEntityList(List<PropertySaleDetailDTO> dtoList);
//}
