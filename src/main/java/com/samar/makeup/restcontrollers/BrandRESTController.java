package com.samar.makeup.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.samar.makeup.entities.Brand;
import com.samar.makeup.repos.BrandRepository;

@RestController
@RequestMapping("/api/brands")
@CrossOrigin("*")
public class BrandRESTController {

    @Autowired
    BrandRepository brandRepository;

    @GetMapping()
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    @GetMapping("/{id}")
    public Brand getBrandById(@PathVariable("id") Long id) {
        return brandRepository.findById(id).get();
    }
}