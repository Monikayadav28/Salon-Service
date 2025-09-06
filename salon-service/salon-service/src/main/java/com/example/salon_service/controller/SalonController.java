package com.example.salon_service.controller;

import com.example.salon_service.Entity.Salon;
import com.example.salon_service.mapper.SalonMapper;
import com.example.salon_service.payload.dto.SalonDTO;
import com.example.salon_service.payload.dto.UserDTO;
import com.example.salon_service.service.SalonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salon")
public class SalonController {

    private final SalonService salonService;

    public SalonController(SalonService salonService) {
        this.salonService = salonService;
    }

    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody  SalonDTO  salonDTO){
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salon = salonService.createSalon(salonDTO , userDTO);

        SalonDTO salonDTO1 = SalonMapper.mapToDTO(salon);
        return ResponseEntity .ok(salonDTO1);
    }


    @PutMapping("/{salonId}")
    public ResponseEntity<SalonDTO> updateSalon(@PathVariable  Long salonId,@RequestBody  SalonDTO  salonDTO) throws Exception {

        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salon = salonService.updateSalon(salonDTO , userDTO , salonId);

        SalonDTO salonDTO1 = SalonMapper.mapToDTO(salon);
        return ResponseEntity .ok(salonDTO1);
    }


    @GetMapping
    public ResponseEntity<List<SalonDTO> > getSalon( ) throws Exception {


        List<Salon> salon = salonService.getAllSalons( );

        List<SalonDTO> salonDTOS = salon.stream().map(salon1 -> {
            SalonDTO salonDTO = SalonMapper.mapToDTO(salon1);
            return salonDTO;
        }
        ).toList();

        return ResponseEntity.ok(salonDTOS);

    }

    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDTO> getSalonById(@PathVariable  Long salonId) throws Exception {


        Salon salon = salonService.getSalonById(salonId);

        SalonDTO salonDTO1 = SalonMapper.mapToDTO(salon);
        return ResponseEntity .ok(salonDTO1);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO> > searchSalonBYCity(@RequestParam ("city") String city ) throws Exception {


        List<Salon> salon = salonService.searchSalonByCity(city );

        List<SalonDTO> salonDTOS = salon.stream().map(salon1 -> {
                    SalonDTO salonDTO = SalonMapper.mapToDTO(salon1);
                    return salonDTO;
                }
        ).toList();

        return ResponseEntity.ok(salonDTOS);

    }


    @GetMapping("/owner")
    public ResponseEntity<SalonDTO> getSalonByOwnerId(@PathVariable Long salonId ) throws Exception {

        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salon = salonService.getSalonByOwnerId(userDTO.getId());

        SalonDTO salonDTO1 = SalonMapper.mapToDTO(salon);
        return ResponseEntity .ok(salonDTO1);
    }

}

