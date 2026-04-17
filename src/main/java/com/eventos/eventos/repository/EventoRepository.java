/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.eventos.eventos.repository;
import com.eventos.eventos.domain.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Date;
/**
 *
 * @author bayro
 */
public interface EventoRepository extends JpaRepository<Evento, Long> {
    
    List<Evento> findByFechaBetween(Date inicio, Date fin);
    List<Evento> findByNombreContaining(String nombre);
    List<Evento> findByActivoTrue();

    public List<Evento> findByActivo(boolean activo);

}

