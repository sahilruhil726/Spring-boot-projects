package com.propertyapp.property.mapper;

import com.propertyapp.property.dto.AdminUploadPropertiesDto;
import com.propertyapp.property.entity.AdminUploadProperties;

public class AdminUploadPropertiesMapper {

    // Entity -> DTO
    public static AdminUploadPropertiesDto toDto(AdminUploadProperties entity) {
        if (entity == null) return null;

        AdminUploadPropertiesDto dto = new AdminUploadPropertiesDto();
        dto.setId(entity.getId());
        dto.setAgentId(entity.getAgentId());
        dto.setLocationUrl(entity.getLocationUrl());
        dto.setOwnername(entity.getOwnername());
        dto.setOwnerNumber(entity.getOwnerNumber());

        return dto;
    }

    // DTO -> Entity
    public static AdminUploadProperties toEntity(AdminUploadPropertiesDto dto) {
        if (dto == null) return null;

        AdminUploadProperties entity = new AdminUploadProperties();
        entity.setId(dto.getId());
        entity.setAgentId(dto.getAgentId());
        entity.setLocationUrl(dto.getLocationUrl());
        entity.setOwnername(dto.getOwnername());
        entity.setOwnerNumber(dto.getOwnerNumber());

        return entity;
    }
}

