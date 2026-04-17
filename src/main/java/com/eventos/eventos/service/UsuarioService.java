/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.eventos.eventos.service;
import com.eventos.eventos.domain.Usuario;
import java.util.List;
/**
 *
 * @author bayro
 */
public interface UsuarioService {

    public List<Usuario> listar();

    public Usuario guardar(Usuario usuario);

    public void eliminar(Usuario usuario);

    public Usuario encontrar(Usuario usuario);

    public List<Usuario> listarPorRol(String nombreRol);

}

