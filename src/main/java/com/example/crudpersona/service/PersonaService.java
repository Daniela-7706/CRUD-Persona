package com.example.crudpersona.service;

import com.example.crudpersona.entity.Persona;
import com.example.crudpersona.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PersonaService {

    @Autowired
    PersonaRepository personaRepository;

    //Obtener todas las personas
    public List<Persona> obtenerPersonas(){
        return personaRepository.findAll();
    }

    //Obtener una persona
    public Optional<Persona> obtenerPersona(Long id){
        return personaRepository.findById(id);
    }

    //Guardar o Actualizar persona
    public Persona guardar(Persona persona){
        personaRepository.save(persona);
        return persona;
    }

    //Eliminar una persona
    public void eliminar(Long id){
        personaRepository.deleteById(id);
    }

}
