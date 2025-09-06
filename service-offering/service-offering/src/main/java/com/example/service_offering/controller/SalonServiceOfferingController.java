package com.example.service_offering.controller;

import com.example.service_offering.dto.CategoryDTO;
import com.example.service_offering.dto.SalonDTO;
import com.example.service_offering.dto.ServiceDTO;
import com.example.service_offering.entity.ServiceOffering;
import com.example.service_offering.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

    @Autowired
    private ServiceOfferingService serviceOfferingService ;



    @PostMapping
    public ResponseEntity<ServiceOffering> createService(@RequestBody ServiceDTO serviceDTO){


        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(serviceDTO.getCategoryId());


        ServiceOffering serviceOffering = serviceOfferingService.createService( salonDTO , serviceDTO , categoryDTO);

        return ResponseEntity.ok(serviceOffering);
    }



    @PostMapping("{id}")
    public ResponseEntity<ServiceOffering> updateService(@PathVariable Long id , @RequestBody ServiceOffering serviceOffering) throws Exception {



        ServiceOffering serviceOffering1 = serviceOfferingService.updateService( id , serviceOffering);

        return ResponseEntity.ok(serviceOffering1);
    }

}
