package com.samar.makeup.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomMakeup", types = { Makeup.class })
public interface MakeupProjection {
    public String getNomMakeup();
}