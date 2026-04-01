package com.example.ejerciciopractico.clinica_veterinaria.service;

import com.example.ejerciciopractico.clinica_veterinaria.model.Duenio;

import java.util.List;

public interface IDuenioService {

    //método para traer a todos los duenios
    //lectura
    public List<Duenio> getDuenios();

    //alta
    public void saveDuenio(Duenio duenio);

    //baja
    public void deleteDuenio(Long id);

    //lectura de un solo objeto
    public Duenio findDuenio(Long id);

    //edición/modificación
    public void editDuenio(Duenio duenio);
}
