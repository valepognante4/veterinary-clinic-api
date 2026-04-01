package com.example.ejerciciopractico.clinica_veterinaria.service;

import com.example.ejerciciopractico.clinica_veterinaria.dto.MascoDuenioDTO;
import com.example.ejerciciopractico.clinica_veterinaria.model.Mascota;

import java.util.List;

public interface IMascotaService {

    //método para traer a todas las mascotas
    //lectura
    public List<Mascota> getMascotas();

    //alta
    public void saveMascota(Mascota masco);

    //baja
    public void deleteMascota(Long id_mascota);

    //lectura de un solo objeto
    public Mascota findMascota(Long id_mascota);

    //edicion/modificación
    public void editMascota(Mascota masco);

    public List<Mascota> getCaniches();

    public List<MascoDuenioDTO> getMascoDuenios();

}
