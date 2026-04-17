/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.eventos.eventos.repository;
import com.eventos.eventos.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 *
 * @author bayro
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByRolNombre(String nombre);

}
