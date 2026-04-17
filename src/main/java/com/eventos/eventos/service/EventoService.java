/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.eventos.eventos.service;

import com.eventos.eventos.domain.Evento;
import java.util.List;
import java.util.Date;
/**
 *
 * @author bayro
 */
public interface EventoService {

    public List<Evento> listar();

    public Evento guardar(Evento evento);

    public void eliminar(Evento evento);

    public Evento encontrar(Evento evento);

    public List<Evento> listarActivos(boolean activo);

    public List<Evento> listarPorFechas(Date inicio, Date fin);

    public List<Evento> buscarPorNombre(String nombre);

}

