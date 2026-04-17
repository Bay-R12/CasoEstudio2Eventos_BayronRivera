/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eventos.eventos.service.impl;

import com.eventos.eventos.domain.Evento;
import com.eventos.eventos.repository.EventoRepository;
import com.eventos.eventos.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Date;
/**
 *
 * @author bayro
 */
@Service
public class EventoServiceImpl implements EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    @Override
    public List<Evento> listar() {
        return eventoRepository.findAll();
    }

    @Override
    public Evento guardar(Evento evento) {
        return eventoRepository.save(evento);
    }

    @Override
    public void eliminar(Evento evento) {
        eventoRepository.delete(evento);
    }

    @Override
    public Evento encontrar(Evento evento) {
        return eventoRepository.findById(evento.getId()).orElse(null);
    }

    @Override
    public List<Evento> listarActivos(boolean activo) {
        return eventoRepository.findByActivo(activo);
    }

    @Override
    public List<Evento> listarPorFechas(Date inicio, Date fin) {
        return eventoRepository.findByFechaBetween(inicio, fin);
    }

    @Override
    public List<Evento> buscarPorNombre(String nombre) {
        return eventoRepository.findByNombreContaining(nombre);
    }
}

