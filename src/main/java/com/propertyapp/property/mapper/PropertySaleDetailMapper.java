package com.propertyapp.property.mapper;

import com.propertyapp.property.dto.PropertySaleDetailDTO;
import com.propertyapp.property.entity.PropertySaleDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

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
