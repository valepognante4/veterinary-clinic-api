package com.example.ejerciciopractico.clinica_veterinaria.controller;

import com.example.ejerciciopractico.clinica_veterinaria.model.Duenio;
import com.example.ejerciciopractico.clinica_veterinaria.service.IDuenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DuenioController {

    @Autowired
    private IDuenioService duenioServ;

    @GetMapping("/duenio/traer")
    public List<Duenio> getDuenios(){
        return duenioServ.getDuenios();
    }

    @PostMapping("/duenio/crear")
    public String saveDuenio(@RequestBody Duenio duenio){
       duenioServ.saveDuenio(duenio);

       return "El duenio fue creado correctamente";
    }

    @DeleteMapping("duenios/borrar/{id}")
    public String deleteDuenio(@PathVariable Long id){
        duenioServ.deleteDuenio(id);
        return "El dueño fue eliminado correctamente";
    }

    @PutMapping("/duenio/editar")
    public Duenio editDuenio(@RequestBody Duenio duenio){
        duenioServ.editDuenio(duenio);

        return duenioServ.findDuenio(duenio.getId());
    }
}
