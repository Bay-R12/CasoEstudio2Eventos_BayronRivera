/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eventos.eventos.service.impl;
import com.eventos.eventos.domain.Rol;
import com.eventos.eventos.repository.RolRepository;
import com.eventos.eventos.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 *
 * @author bayro
 */
@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolRepository rolRepository;

    @Override
    public List<Rol> listar() {
        return rolRepository.findAll();
    }

    @Override
    public Rol guardar(Rol rol) {
        return rolRepository.save(rol);
    }

    @Override
    public void eliminar(Rol rol) {
        rolRepository.delete(rol);
    }

    @Override
    public Rol encontrar(Rol rol) {
        return rolRepository.findById(rol.getId()).orElse(null);
    }
}
