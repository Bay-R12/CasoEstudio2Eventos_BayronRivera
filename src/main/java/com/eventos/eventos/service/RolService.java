/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.eventos.eventos.service;
import com.eventos.eventos.domain.Rol;
import java.util.List;
/**
 *
 * @author bayro
 */
public interface RolService {

    public List<Rol> listar();

    public Rol guardar(Rol rol);

    public void eliminar(Rol rol);

    public Rol encontrar(Rol rol);

}
