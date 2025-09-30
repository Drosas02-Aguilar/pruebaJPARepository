/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.ServicorEscuela.RestController;

import com.digis01.ServicorEscuela.DAORepo.IMateriaRepository;
import com.digis01.ServicorEscuela.JPA.Materia;
import com.digis01.ServicorEscuela.JPA.Result;
import com.digis01.ServicorEscuela.Service.MateriaService;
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


@RequestMapping("materiaapi")
@RestController 
@CrossOrigin(origins = "*")
public class MateriaRestController {
    
    @Autowired
    private IMateriaRepository iMateriaRepository; 
    @Autowired
    private MateriaService materiaService;
    
    @GetMapping("/All")
    public ResponseEntity getall(){
    Result result = materiaService.GetAll();
    return ResponseEntity.status(result.status).body(result);
    }
    
    @GetMapping("/get/{id}")
    public ResponseEntity getById(@PathVariable int id){
    Result result = materiaService.GetById(id);
    return ResponseEntity.status(result.status).body(result);
    }
    
    /* ====== CREATE ====== */
    @PostMapping("/agregar")
    public ResponseEntity add(@RequestBody Materia materia) {
        Result r = materiaService.Add(materia);
        return ResponseEntity.status(r.status).body(r);
    }

    /* ====== UPDATE  ====== */
    @PutMapping("/update/{id}")
    public ResponseEntity update(@PathVariable int id, @RequestBody Materia materia) {
        Result r = materiaService.Update(id, materia);
        return ResponseEntity.status(r.status).body(r);
    }

    /* ====== DELETE ====== */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity delete(@PathVariable int id) {
        Result r = materiaService.Delete(id);
        return ResponseEntity.status(r.status).body(r);
    }

    /* ====== PATCH: cambiar activa/aciva rápidamente ====== */
    @PatchMapping("/{id}/activa")
    public ResponseEntity setActiva(@PathVariable int id, @RequestParam int activa) {
        Result r = materiaService.SetActiva(id, activa);
        return ResponseEntity.status(r.status).body(r);
    }
    
}
