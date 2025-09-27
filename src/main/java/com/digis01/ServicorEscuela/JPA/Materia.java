/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.ServicorEscuela.JPA;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MATERIA")
public class Materia {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "IDMATERIA")
  private int idmateria;

  @Column(name = "nombre", length = 50)
  private String nombre;

  @Column(name = "clave", length = 20, unique = true)
  private String clave;

  @Column(name = "activa", nullable = false)
  private Integer aciva; 

  @JsonIgnore
  @OneToMany(mappedBy = "materia"
            
    )
  
 
  
  public List<Profesor> profesores = new ArrayList<>();
  
  
  

    public List<Profesor> getProfesores() {
        return profesores;
    }

    public void setProfesores(List<Profesor> profesores) {
        this.profesores = profesores;
    }

  
  
  
    public int getIdmateria() {
        return idmateria;
    }

    public void setIdmateria(int idmateria) {
        this.idmateria = idmateria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public Integer getAciva() {
        return aciva;
    }

    public void setAciva(Integer aciva) {
        this.aciva = aciva;
    }
  
  
    
}
