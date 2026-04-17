/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eventos.eventos.controller;

import com.eventos.eventos.domain.Evento;
import com.eventos.eventos.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 *
 * @author bayro
 */
@Controller
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    public String listar(Model model) {
        List<Evento> eventos = eventoService.listar();
        model.addAttribute("eventos", eventos);
        return "eventos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Evento evento) {
        return "eventos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(Evento evento) {
        eventoService.guardar(evento);
        return "redirect:/eventos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Evento evento) {
        eventoService.eliminar(evento);
        return "redirect:/eventos";
    }

    @GetMapping("/editar/{id}")
    public String editar(Evento evento, Model model) {
        evento = eventoService.encontrar(evento);
        model.addAttribute("evento", evento);
        return "eventos/formulario";
    }
    
    @GetMapping("/")
    public String inicio() {
    return "redirect:/eventos";
    }
    
}
