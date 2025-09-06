package com.example.salon_service.service.impl;

import com.example.salon_service.Entity.Salon;
import com.example.salon_service.payload.dto.SalonDTO;
import com.example.salon_service.payload.dto.UserDTO;
import com.example.salon_service.repository.SalonRepository;
import com.example.salon_service.service.SalonService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    public SalonServiceImpl(SalonRepository salonRepository) {
        this.salonRepository = salonRepository;
    }

    @Override
    public Salon createSalon(SalonDTO req, UserDTO user) {
        Salon salon = new Salon();
        salon.setName(req.getName());
        salon.setAddress(req.getAddress());
        salon.setEmail(req.getEmail());
        salon.setCity(req.getCity());
        salon.setImages(req.getImages());
        salon.setOwnerId(user.getId());
        salon.setOpenTime(req.getOpenTime());
        salon.setCloseTime(req.getCloseTime()); // entity ka field 'closetime'
        salon.setPhoneNumber(req.getPhoneNumber()); // entity ka field 'phonenumber'
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDTO req, UserDTO user, Long salonId) throws Exception {
        Salon existingSalon = salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not exist"));

        if (!existingSalon.getOwnerId().equals(user.getId())) {
            throw new Exception("You are not authorized to update this salon");
        }

        existingSalon.setName(req.getName());
        existingSalon.setAddress(req.getAddress());
        existingSalon.setEmail(req.getEmail());
        existingSalon.setCity(req.getCity());
        existingSalon.setImages(req.getImages());
        existingSalon.setOwnerId(user.getId());
        existingSalon.setOpenTime(req.getOpenTime());
        existingSalon.setCloseTime(req.getCloseTime()); // entity field
        existingSalon.setPhoneNumber(req.getPhoneNumber()); // entity field



        return salonRepository.save(existingSalon);
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        return salonRepository.findById(salonId)
                .orElseThrow(() -> new Exception("Salon not exist"));
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }



    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalonByCity(city);
    }
}
