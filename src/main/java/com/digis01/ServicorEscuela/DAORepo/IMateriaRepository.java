/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.digis01.ServicorEscuela.DAORepo;

import com.digis01.ServicorEscuela.JPA.Materia;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author digis
 */
public interface IMateriaRepository extends JpaRepository<Materia, Integer>{
    Optional<Materia> findByClaveIgnoreCase(String clave);
    
}
