
package com.digis01.ServicorEscuela.Service;

import com.digis01.ServicorEscuela.DAORepo.IMateriaRepository;
import com.digis01.ServicorEscuela.DAORepo.IProfesorRepository;
import com.digis01.ServicorEscuela.JPA.Materia;
import com.digis01.ServicorEscuela.JPA.Profesor;
import com.digis01.ServicorEscuela.JPA.Result;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProfesorService {
    @Autowired
   private IProfesorRepository iProfesorRepository;
   
    @Autowired
    private IMateriaRepository iMateriaRepository;
    
    
    public Result getAll(){
       Result result = new Result();
        
        try{
            
            result.correct = true;
            result.object = iProfesorRepository.findAll();
            result.status = 200;
            
            
        }catch(Exception ex){
         result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
    
    return result;
    }
           
    
      public Result GetById(int id) {
        Result result = new Result();
        try {
            Optional<Profesor> profesor = iProfesorRepository.findById(id);
            if (profesor.isPresent()) {
                result.object = profesor.get();
                result.correct = true;
                result.status = 200;
            } else {
                result.correct = false;
                result.errorMessage = "Profesor con id " + id + " no encontrado.";
                result.status = 404;
            }
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }
      
       public Result ProfesorMateria(int id) {
        Result result = new Result();
        try {
            Optional<Profesor> profesor = iProfesorRepository.findById(id);
            if (profesor.isPresent()) {
                result.object = profesor.get();
                result.correct = true;
                result.status = 200;
            } else {
                result.correct = false;
                result.errorMessage = "Profesor con id " + id + " no encontrado.";
                result.status = 404;
            }
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }
      

       public Result Add(Profesor profesor, Materia materia) {
        Result result = new Result();
        try {
            // Relación Materia (si viene id)
            if (materia.getProfesores() !=null) {
               materia.getProfesores().forEach(p -> p.setMateria(materia));
            }

            Profesor profesorbd = iProfesorRepository.save(profesor);
            result.correct = true;
            result.status = 201; 
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }

       
       public Result Update(int id, Profesor profesor) {
        Result result = new Result();
        try {
            Optional<Profesor> opt = iProfesorRepository.findById(id);
            if (opt.isEmpty()) {
                result.correct = false;
                result.status = 404;
                result.errorMessage = "Profesor con id " + id + " no encontrado.";
                return result;
            }
            Profesor existing = opt.get();

            // Materia si vino
            if (profesor.getMateria() != null && profesor.getMateria().getIdmateria() > 0) {
                int idMat = profesor.getMateria().getIdmateria();
                Optional<Materia> materia = iMateriaRepository.findById(idMat);
                if (materia.isPresent()) {
                    existing.setMateria(materia.get());
                } else {
                    result.correct = false;
                    result.status = 404;
                    result.errorMessage = "Materia con id " + idMat + " no encontrada.";
                    return result;
                }
            }

            existing.setNombre(profesor.getNombre());
            existing.setApellidoPaterno(profesor.getApellidoPaterno());
            existing.setApellidoMaterno(profesor.getApellidoMaterno());
            existing.setEmail(profesor.getEmail());
            existing.setTelefono(profesor.getTelefono());

            LocalDate fi = profesor.getFechaIngreso();
            if (fi != null) existing.setFechaIngreso(fi);

            BigDecimal sal = profesor.getSalario();
            if (sal != null) existing.setSalario(sal);

            if (profesor.getEstatus() != null) existing.setEstatus(profesor.getEstatus());

            // Si usas username (deja un solo campo en la entidad):
            if (profesor.getUsername() != null) existing.setUsername(profesor.getUsername());

            Profesor actualizado = iProfesorRepository.save(existing);

            result.object = actualizado;
            result.correct = true;
            result.status = 200;

        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }
       
   public Result Patch(int id, Map<String, Object> cambios) {
        Result result = new Result();
        try {
            Optional<Profesor> opt = iProfesorRepository.findById(id);
            if (opt.isEmpty()) {
                result.correct = false;
                result.status = 404;
                result.errorMessage = "Profesor con id " + id + " no encontrado.";
                return result;
            }
            Profesor existing = opt.get();

            if (cambios.containsKey("nombre"))
                existing.setNombre(String.valueOf(cambios.get("nombre")));
            if (cambios.containsKey("apellidoPaterno"))
                existing.setApellidoPaterno(String.valueOf(cambios.get("apellidoPaterno")));
            if (cambios.containsKey("apellidoMaterno"))
                existing.setApellidoMaterno(String.valueOf(cambios.get("apellidoMaterno")));
            if (cambios.containsKey("email"))
                existing.setEmail(String.valueOf(cambios.get("email")));
            if (cambios.containsKey("telefono"))
                existing.setTelefono(String.valueOf(cambios.get("telefono")));
            if (cambios.containsKey("fechaIngreso") && cambios.get("fechaIngreso") != null)
                existing.setFechaIngreso(LocalDate.parse(String.valueOf(cambios.get("fechaIngreso"))));
            if (cambios.containsKey("salario") && cambios.get("salario") != null)
                existing.setSalario(new BigDecimal(String.valueOf(cambios.get("salario"))));
            if (cambios.containsKey("estatus") && cambios.get("estatus") != null)
                existing.setEstatus(Integer.valueOf(String.valueOf(cambios.get("estatus"))));
            if (cambios.containsKey("username"))
                existing.setUsername(String.valueOf(cambios.get("username")));

            if (cambios.containsKey("materiaId") && cambios.get("materiaId") != null) {
                int idMat = Integer.parseInt(String.valueOf(cambios.get("materiaId")));
                Optional<Materia> materia = iMateriaRepository.findById(idMat);
                if (materia.isPresent()) {
                    existing.setMateria(materia.get());
                } else {
                    result.correct = false;
                    result.status = 404;
                    result.errorMessage = "Materia con id " + idMat + " no encontrada.";
                    return result;
                }
            }

            Profesor actualizado = iProfesorRepository.save(existing);
            result.object = actualizado;
            result.correct = true;
            result.status = 200;

        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }
   
   public Result Delete(int id) {
        Result result = new Result();
        try {
            boolean exists = iProfesorRepository.existsById(id);
            if (!exists) {
                result.correct = false;
                result.errorMessage = "Profesor con id " + id + " no encontrado.";
                result.status = 404;
                return result;
            }
            iProfesorRepository.deleteById(id);
            result.correct = true;
            result.status = 200;
            result.object = null;
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }
   
   public Result SetEstatus(int id, int estatus) {
        Result result = new Result();
        try {
            Optional<Profesor> profesor = iProfesorRepository.findById(id);
            if (!profesor.isPresent()) {
                result.correct = false;
                result.status = 404;
                result.errorMessage = "Profesor con id " + id + " no encontrado.";
                return result;
            }
            Profesor p = profesor.get();
            p.setEstatus(estatus);
            iProfesorRepository.save(p);

            result.correct = true;
            result.status = 200;
            result.object = Map.of("idProfesor", p.getIdprofesor(), "estatus", p.getEstatus());
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }

    public Result ListByMateria(int idmateria) {
        Result result = new Result();
        try {
            List<Profesor> lista = iProfesorRepository.findByMateria_Idmateria(idmateria);
            result.objects = new ArrayList<>(lista.stream().map(p -> (Object)p).toList());
            result.correct = true;
            result.status = 200;
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }

    public Result CountByMateria(int idmateria) {
        Result result = new Result();
        try {
            int count = iProfesorRepository.countByMateria_Idmateria(idmateria);
            result.object = Map.of("idmateria", idmateria, "profesores", count);
            result.correct = true;
            result.status = 200;
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }       
      
    
}
