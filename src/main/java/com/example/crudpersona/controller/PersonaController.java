package com.example.crudpersona.controller;

import com.example.crudpersona.entity.Persona;
import com.example.crudpersona.service.PersonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/personas")
@Tag(name="Persona", description = "CRUD de persona")
public class PersonaController {

    @Autowired
    PersonaService personaService;

    //Obtener todas las personas
    @Operation(summary = "Obtener todas las personas")
    @GetMapping
    public List<Persona> getAllPersonas() {
        return personaService.obtenerPersonas();
    }

    //Crear persona
    @Operation(summary = "Crear persona")
    @PostMapping
    public Persona savePersona(@RequestBody Persona persona) {
        personaService.guardar(persona);
        return persona;
    }

    //Actualizar persona
    @Operation(summary = "Actualizar persona")
    @PutMapping("/{id}")
    public Persona updatePersona(@PathVariable("id") Long id, @RequestBody Persona persona){
        persona.setId(id);
        personaService.guardar(persona);
        return persona;
    }

    //Eliminar persona
    @Operation(summary = "Eliminar persona")
    @DeleteMapping("/{id}")
    public void deletePersona(@PathVariable("id") Long id) {
        personaService.eliminar(id);
    }

    //Obtener una persona
    @Operation(summary = "Obtener persona por Id")
    @GetMapping("/{id}")
    public Optional<Persona> getById(@PathVariable("id") Long id) {
        return personaService.obtenerPersona(id);
    }

}
