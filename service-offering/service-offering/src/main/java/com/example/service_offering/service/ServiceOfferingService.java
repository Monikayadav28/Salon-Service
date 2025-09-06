package com.example.service_offering.service;

import com.example.service_offering.dto.CategoryDTO;
import com.example.service_offering.dto.SalonDTO;
import com.example.service_offering.dto.ServiceDTO;
import com.example.service_offering.entity.ServiceOffering;

import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDTO salonDTO , ServiceDTO serviceDTO , CategoryDTO  categoryDTO);

    ServiceOffering updateService(Long serviceId , ServiceOffering service) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long salonId , Long categoryId );

    Set<ServiceOffering> getServiceByIds(Set<Long> ids);

    ServiceOffering getServiceById(Long id ) throws Exception;
}

