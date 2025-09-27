/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.ServicorEscuela.RestController;

import com.digis01.ServicorEscuela.DAORepo.IMateriaRepository;
import com.digis01.ServicorEscuela.DAORepo.IProfesorRepository;
import com.digis01.ServicorEscuela.JPA.Materia;
import com.digis01.ServicorEscuela.JPA.Profesor;
import com.digis01.ServicorEscuela.JPA.Result;
import com.digis01.ServicorEscuela.Service.ProfesorService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("profesoresapi")
@RestController
@CrossOrigin(origins = "*")

public class ProfesorRestController {
    
    @Autowired
   private IProfesorRepository iProfesorRepository;
   
    @Autowired
    private IMateriaRepository iMateriaRepository;
    
    @Autowired
    private ProfesorService profesorService;
    
      @GetMapping("/all")
    public ResponseEntity getAll() {
        Result result = profesorService.getAll();
        return ResponseEntity.status(result.status).body(result);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable int id) {
        Result result = profesorService.GetById(id);
        return ResponseEntity.status(result.status).body(result);
    }

    @PostMapping("agregar")
    public ResponseEntity create(@RequestBody Profesor profesor, Materia materia) {
        Result r = profesorService.Add(profesor, materia);
        return ResponseEntity.status(r.status).body(r);
    }
    
    @PutMapping("update/{id}")
    public ResponseEntity update(@PathVariable int id, @RequestBody Profesor profesor) {
        Result r = profesorService.Update(id, profesor);
        return ResponseEntity.status(r.status).body(r);
    }
    
    @GetMapping("profesormaterias/{id}")
    public ResponseEntity ProfesorMaterias(@PathVariable int id) {
        Result result = profesorService.ProfesorMateria(id);
        return ResponseEntity.status(result.status).body(result);
    }
    
     @PatchMapping("updateporcampo/{id}")
    public ResponseEntity patch(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        Result r = profesorService.Patch(id, cambios);
        return ResponseEntity.status(r.status).body(r);
    }
    
        @DeleteMapping("delete/{id}")
        public ResponseEntity Delete(@PathVariable int id){
            Result result = profesorService.Delete(id);
        return ResponseEntity.status(result.status).body(result);
        }
    
    // pacht/entidad/{id} - estatus  ->  PATCH /profesoresapi/{id}/estatus?estatus=0|1
    @PatchMapping("/{id}/estatus")
    public ResponseEntity setEstatus(@PathVariable int id, @RequestParam int estatus) {
        Result r = profesorService.SetEstatus(id, estatus);
        return ResponseEntity.status(r.status).body(r);
    }

    // Servicio adicional: listar por materia  ->  GET /profesoresapi/by-materia/{idmateria}
    @GetMapping("/by-materia/{idmateria}")
    public ResponseEntity byMateria(@PathVariable int idmateria) {
        Result r = profesorService.ListByMateria(idmateria);
        return ResponseEntity.status(r.status).body(r);
    }

    // Servicio adicional: contar por materia  ->  GET /profesoresapi/materia/{idmateria}/count
    @GetMapping("/materia/{idmateria}/count")
    public ResponseEntity countByMateria(@PathVariable int idmateria) {
        Result r = profesorService.CountByMateria(idmateria);
        return ResponseEntity.status(r.status).body(r);
    }
    
    
}
