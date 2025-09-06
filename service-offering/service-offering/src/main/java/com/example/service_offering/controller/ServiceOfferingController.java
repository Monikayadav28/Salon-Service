package com.example.service_offering.controller;

import com.example.service_offering.entity.ServiceOffering;
import com.example.service_offering.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")
public class ServiceOfferingController {

    @Autowired
    private ServiceOfferingService serviceOfferingService;

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<ServiceOffering>> getServicesBySalonId(@PathVariable Long  salonId , @RequestParam ( required = false) Long categoryId){

        Set<ServiceOffering> serviceOffering = serviceOfferingService.getAllServiceBySalonId(salonId , categoryId);

        return ResponseEntity.ok(serviceOffering);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffering> getServiceById(@PathVariable Long  id ) throws Exception {

        ServiceOffering serviceOffering = serviceOfferingService.getServiceById(id);


        return ResponseEntity.ok(serviceOffering);
    }


    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServiceByIds(@PathVariable   Set<Long> ids ){

        Set<ServiceOffering> serviceOffering = serviceOfferingService.getServiceByIds(ids);

        return ResponseEntity.ok(serviceOffering);
    }


}
