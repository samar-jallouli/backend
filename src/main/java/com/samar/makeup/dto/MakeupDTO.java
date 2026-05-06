package com.samar.makeup.dto;

import java.util.Date;

public class MakeupDTO {
    private Long idMakeup;
    private String nomMakeup;
    private Double prixMakeup;
    private Date dateCreation;
    private Long brandId;

    public Long getIdMakeup() { return idMakeup; }
    public void setIdMakeup(Long idMakeup) { this.idMakeup = idMakeup; }

    public String getNomMakeup() { return nomMakeup; }
    public void setNomMakeup(String nomMakeup) { this.nomMakeup = nomMakeup; }

    public Double getPrixMakeup() { return prixMakeup; }
    public void setPrixMakeup(Double prixMakeup) { this.prixMakeup = prixMakeup; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public Long getBrandId() { return brandId; }
    public void setBrandId(Long brandId) { this.brandId = brandId; }
}
