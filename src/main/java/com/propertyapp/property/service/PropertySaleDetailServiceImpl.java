package com.propertyapp.property.service;

import com.propertyapp.property.dto.PropertySaleDetailDTO;
import com.propertyapp.property.entity.Property;
import com.propertyapp.property.entity.PropertySaleDetail;
import com.propertyapp.property.mapper.PropertySaleDetailMapper;
import com.propertyapp.property.rep.PropertyRepository;
import com.propertyapp.property.rep.PropertySaleDetailRepository;
import com.propertyapp.property.serviceinterfc.PropertySaleDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PropertySaleDetailServiceImpl implements PropertySaleDetailService {

    @Autowired
    private PropertySaleDetailRepository saleDetailRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private PropertySaleDetailMapper mapper;



    @Override
    @Transactional
    public PropertySaleDetailDTO createSaleDetail(PropertySaleDetailDTO dto) {
        Property property = propertyRepository.findById(dto.getPropertyId())
            .orElseThrow(() -> new NoSuchElementException("Property not found with ID: " + dto.getPropertyId()));

        Optional<PropertySaleDetail> existingSale = saleDetailRepository.findByPropertyId(dto.getPropertyId());
        if (existingSale.isPresent()) {
            throw new IllegalStateException("Property with ID " + dto.getPropertyId() + " is already sold.");
        }

        PropertySaleDetail entity = mapper.toEntity(dto);
        entity.setProperty(property);
        entity.setSold(true);

        property.setSold(true);
        propertyRepository.save(property);

        PropertySaleDetail saved = saleDetailRepository.save(entity);
        return mapper.toDTO(saved);
    }

    @Override
    public PropertySaleDetailDTO getSaleDetailById(String id) {
        PropertySaleDetail saleDetail = saleDetailRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Sale detail not found with ID: " + id));
        return mapper.toDTO(saleDetail);
    }

    @Override
    public Optional<PropertySaleDetailDTO> getSaleDetailByPropertyId(String propertyId) {
        Optional<PropertySaleDetail> saleDetailOpt = saleDetailRepository.findByPropertyId(propertyId);
        return saleDetailOpt.map(mapper::toDTO);
    }

    @Override
    public List<PropertySaleDetailDTO> getAllSaleDetails() {
        List<PropertySaleDetail> saleDetails = saleDetailRepository.findAll();
        return saleDetails.stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public PropertySaleDetailDTO updateSaleDetail(String id, PropertySaleDetailDTO dto) {
        PropertySaleDetail existing = saleDetailRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Sale detail not found with ID: " + id));

        existing.setUsername(dto.getUsername());
        existing.setContactNumber(dto.getContactNumber());
        existing.setEmail(dto.getEmail());
        existing.setSalePrice(dto.getSalePrice());
        existing.setSaleDate(dto.getSaleDate());
        existing.setUserId(dto.getUserId());

        if (dto.getPropertyName() != null) {
            Property property = propertyRepository.findById(dto.getPropertyName())
                    .orElseThrow(() -> new NoSuchElementException("Property not found with ID: " + dto.getPropertyName()));
            existing.setProperty(property);
        }

        PropertySaleDetail updated = saleDetailRepository.save(existing);
        return mapper.toDTO(updated);
    }

    @Override
    public void deleteSaleDetail(String id) {
        PropertySaleDetail existing = saleDetailRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Sale detail not found with ID: " + id));
        saleDetailRepository.delete(existing);
    }
}
