package com.propertyapp.property.serviceinterfc;
import java.util.List;

import com.propertyapp.property.dto.PartnerAdDTO;

public interface PartnerAdService {
    PartnerAdDTO createAd(PartnerAdDTO adDTO);
    List<PartnerAdDTO> getAllAds();
    List<PartnerAdDTO> getApprovedAds();
    PartnerAdDTO updateAd(String id, PartnerAdDTO adDTO);
    void deleteAd(String id);
}