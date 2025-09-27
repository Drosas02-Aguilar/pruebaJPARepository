/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.digis01.ServicorEscuela.DAORepo;

import com.digis01.ServicorEscuela.JPA.Profesor;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IProfesorRepository  extends JpaRepository<Profesor, Integer>{
  List<Profesor> findByNombreContainingIgnoreCase(String nombre);

  Optional<Profesor> findByEmailIgnoreCase(String email);

  int countByMateria_Idmateria(int idmateria);

  List<Profesor> findByMateria_Idmateria(int idmateria);
}
