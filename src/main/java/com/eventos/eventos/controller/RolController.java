/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eventos.eventos.controller;

import com.eventos.eventos.domain.Rol;
import com.eventos.eventos.service.RolService;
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
@RequestMapping("/roles")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping
    public String listar(Model model) {
        List<Rol> roles = rolService.listar();
        model.addAttribute("roles", roles);
        return "roles/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Rol rol) {
        return "roles/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(Rol rol) {
        rolService.guardar(rol);
        return "redirect:/roles";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Rol rol) {
        rolService.eliminar(rol);
        return "redirect:/roles";
    }

    @GetMapping("/editar/{id}")
    public String editar(Rol rol, Model model) {
        rol = rolService.encontrar(rol);
        model.addAttribute("rol", rol);
        return "roles/formulario";
    }
}
