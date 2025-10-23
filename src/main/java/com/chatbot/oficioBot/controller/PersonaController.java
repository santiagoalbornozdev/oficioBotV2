package com.chatbot.oficioBot.controller;

import com.chatbot.oficioBot.model.Persona;
import com.chatbot.oficioBot.repository.PersonaRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {
    private final PersonaRepository personaRepository;

    public PersonaController(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }

    @GetMapping("/oficio/{oficio}")
    public List<Persona> obtenerPorOficio(@PathVariable String oficio) {
        return personaRepository.findByOficioIgnoreCase(oficio);
    }
}
