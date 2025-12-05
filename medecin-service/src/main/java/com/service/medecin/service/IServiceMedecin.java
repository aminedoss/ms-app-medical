package com.service.medecin.service;


import com.service.medecin.entities.Medecin;

import java.util.List;

public interface IServiceMedecin {

    public Medecin addMedecin(Medecin medecin);
    public List<Medecin> getAllMedecins();
}
