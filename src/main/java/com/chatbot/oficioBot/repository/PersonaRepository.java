package com.chatbot.oficioBot.repository;

import com.chatbot.oficioBot.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
    List<Persona> findByOficioIgnoreCase(String oficio);
}
