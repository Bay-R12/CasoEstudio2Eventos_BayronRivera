/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eventos.eventos.controller;

import com.eventos.eventos.domain.Usuario;
import com.eventos.eventos.domain.Rol;
import com.eventos.eventos.service.UsuarioService;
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
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    @GetMapping
    public String listar(Model model) {
        List<Usuario> usuarios = usuarioService.listar();
        model.addAttribute("usuarios", usuarios);
        return "usuarios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Usuario usuario, Model model) {
        List<Rol> roles = rolService.listar();
        model.addAttribute("roles", roles);
        return "usuarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Usuario usuario) {
        usuarioService.eliminar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(Usuario usuario, Model model) {
        usuario = usuarioService.encontrar(usuario);
        List<Rol> roles = rolService.listar();
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", roles);
        return "usuarios/formulario";
    }
}
