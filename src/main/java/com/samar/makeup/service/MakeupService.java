package com.samar.makeup.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.samar.makeup.dto.MakeupDTO;
import com.samar.makeup.entities.Brand;
import com.samar.makeup.entities.Makeup;

public interface MakeupService {
    MakeupDTO saveMakeup(MakeupDTO m);
    MakeupDTO updateMakeup(MakeupDTO m);
    void deleteMakeup(Makeup M);
    void deleteMakeupById(Long id);
    Makeup getMakeup(Long id);
    List<Makeup> getAllMakeup();
    List<Makeup> findByNomMakeup(String nom);
    List<Makeup> findByNomMakeupContains(String nom);
    List<Makeup> findByNomPrix(String nom, Double prix);
    List<Makeup> findByBrand(Brand brand);
    List<Makeup> findByBrandIdB(Long id);
    List<Makeup> findByOrderByNomMakeupAsc();
    List<Makeup> trierMakeupNomsPrix();
    List<Brand> getAllBrands();
    Page<Makeup> getAllMakeupParPage(int page, int size);
    MakeupDTO convertEntityToDto(Makeup makeup);
    Makeup convertDtoToEntity(MakeupDTO makeupDTO);
}