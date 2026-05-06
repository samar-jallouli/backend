package com.samar.makeup.restcontrollers;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samar.makeup.dto.MakeupDTO;
import com.samar.makeup.entities.Makeup;
import com.samar.makeup.service.MakeupService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class MakeupRESTController {

    @Autowired
    MakeupService makeupService;

    @GetMapping("/all")
    public List<MakeupDTO> getAllMakeups() {
        return makeupService.getAllMakeup()
                .stream()
                .map(makeupService::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/getbyid/{id}")
    public MakeupDTO getMakeupById(@PathVariable("id") Long id) {
        return makeupService.convertEntityToDto(makeupService.getMakeup(id));
    }

    @PostMapping("/addmakeup")
    public MakeupDTO createMakeup(@RequestBody MakeupDTO makeupDTO) {
        return makeupService.saveMakeup(makeupDTO);
    }

    @PutMapping("/updatemakeup")
    public MakeupDTO updateMakeup(@RequestBody MakeupDTO makeupDTO) {
        return makeupService.updateMakeup(makeupDTO);
    }

    @DeleteMapping("/delmakeup/{id}")
    public void deleteMakeup(@PathVariable("id") Long id) {
        makeupService.deleteMakeupById(id);
    }

    @GetMapping("/makeupsbrand/{idB}")
    public List<Makeup> getMakeupsByBrandId(@PathVariable("idB") Long idB) {
        return makeupService.findByBrandIdB(idB);
    }

    @GetMapping("/makeupsByName/{nom}")
    public List<Makeup> findByNomMakeupContains(@PathVariable("nom") String nom) {
        return makeupService.findByNomMakeupContains(nom);
    }
}
