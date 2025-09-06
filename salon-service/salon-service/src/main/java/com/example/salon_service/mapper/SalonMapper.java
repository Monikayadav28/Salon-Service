package com.example.salon_service.mapper;

import com.example.salon_service.Entity.Salon;
import com.example.salon_service.payload.dto.SalonDTO;

import java.util.ArrayList;

public class SalonMapper {

    public static SalonDTO mapToDTO(Salon salon){
        SalonDTO salonDTO = new SalonDTO();

        salonDTO.setId(salon.getId());
        salonDTO.setAddress(salon.getAddress());
        salonDTO.setCity(salon.getCity());
        salonDTO.setEmail(salon.getEmail());
        salonDTO.setImages(salon.getImages());
        salonDTO.setOwnerId(salon.getOwnerId());
        salonDTO.setOpenTime(salon.getOpenTime());
        salonDTO.setCloseTime(salon.getCloseTime());

        salonDTO.setPhoneNumber(salon.getPhoneNumber());


        if (salon.getImages() != null) {
            salonDTO.setImages(new ArrayList<>(salon.getImages()));
        }
        return salonDTO;

    }
}
