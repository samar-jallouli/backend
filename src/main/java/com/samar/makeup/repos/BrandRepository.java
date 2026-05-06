package com.samar.makeup.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.samar.makeup.entities.Brand;

@RepositoryRestResource(path = "brands")
@CrossOrigin("http://localhost:4200/")
public interface BrandRepository extends JpaRepository<Brand, Long> {
}