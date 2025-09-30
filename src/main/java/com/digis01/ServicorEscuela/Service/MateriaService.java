/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.ServicorEscuela.Service;

import com.digis01.ServicorEscuela.DAORepo.IMateriaRepository;
import com.digis01.ServicorEscuela.DAORepo.IProfesorRepository;
import com.digis01.ServicorEscuela.JPA.Materia;
import com.digis01.ServicorEscuela.JPA.Profesor;
import com.digis01.ServicorEscuela.JPA.Result;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MateriaService {

    @Autowired
    private IProfesorRepository iProfesorRepository;

    @Autowired
    private IMateriaRepository iMateriaRepository;

    public Result GetAll() {
        Result result = new Result();
        try {
            result.object = iMateriaRepository.findAll();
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

    public Result GetById(int id) {
        Result result = new Result();
        try {
            Optional<Materia> materia = iMateriaRepository.findById(id);
            if (materia.isPresent()) {
                result.object = materia.get();
                result.correct = true;
                result.status = 200;
            } else {
                result.correct = false;
                result.errorMessage = "Materia con id " + id + " no encontrado.";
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

    public Result Add(Materia materia) {
        Result result = new Result();
        try {
            // Validaciones básicas
            if (materia == null) {
                result.correct = false;
                result.status = 400;
                result.errorMessage = "Objeto Materia nulo.";
                return result;
            }
            if (materia.getNombre() == null || materia.getNombre().isBlank()) {
                result.correct = false;
                result.status = 400;
                result.errorMessage = "El nombre de la materia es requerido.";
                return result;
            }
            if (materia.getClave() == null || materia.getClave().isBlank()) {
                result.correct = false;
                result.status = 400;
                result.errorMessage = "La clave de la materia es requerida.";
                return result;
            }

            // Unicidad de clave (case-insensitive) si tu repo la soporta
            Optional<Materia> dup = iMateriaRepository.findByClaveIgnoreCase(materia.getClave());
            if (dup.isPresent()) {
                result.correct = false;
                result.status = 409; // Conflict
                result.errorMessage = "La clave ya está registrada para otra materia.";
                return result;
            }

            // Valor por defecto para activa/aciva si viene null
            if (materia.getAciva() == null) {
                materia.setAciva(1);
            }

            Materia guardada = iMateriaRepository.save(materia);

            result.object = guardada;
            result.correct = true;
            result.status = 201; // Created
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }

    /* ==================== UPDATE (full) ==================== */
    public Result Update(int id, Materia incoming) {
        Result result = new Result();
        try {
            Optional<Materia> opt = iMateriaRepository.findById(id);
            if (opt.isEmpty()) {
                result.correct = false;
                result.status = 404;
                result.errorMessage = "Materia con id " + id + " no encontrada.";
                return result;
            }

            Materia existing = opt.get();

            // Si cambia la clave, verificar unicidad
            if (incoming.getClave() != null && !incoming.getClave().isBlank()) {
                String nuevaClave = incoming.getClave();
                Optional<Materia> dup = iMateriaRepository.findByClaveIgnoreCase(nuevaClave);
                if (dup.isPresent() && dup.get().getIdmateria() != existing.getIdmateria()) {
                    result.correct = false;
                    result.status = 409;
                    result.errorMessage = "La clave ya está registrada para otra materia.";
                    return result;
                }
                existing.setClave(nuevaClave);
            }

            if (incoming.getNombre() != null && !incoming.getNombre().isBlank()) {
                existing.setNombre(incoming.getNombre());
            }

            // aciva (tu columna se llama ACIVA; respetamos el nombre del campo en la entidad)
            if (incoming.getAciva() != null) {
                existing.setAciva(incoming.getAciva());
            }

            Materia actualizada = iMateriaRepository.save(existing);

            result.object = actualizada;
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

    /* ==================== DELETE ==================== */
    public Result Delete(int id) {
        Result result = new Result();
        try {
            boolean exists = iMateriaRepository.existsById(id);
            if (!exists) {
                result.correct = false;
                result.status = 404;
                result.errorMessage = "Materia con id " + id + " no encontrada.";
                return result;
            }

            iMateriaRepository.deleteById(id);

            result.correct = true;
            result.status = 200;
            result.object = null; // opcional
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }

    /* =====  Cambiar activa/aciva rápidamente ===== */
    public Result SetActiva(int id, int activa) {
        Result result = new Result();
        try {
            Optional<Materia> opt = iMateriaRepository.findById(id);
            if (opt.isEmpty()) {
                result.correct = false;
                result.status = 404;
                result.errorMessage = "Materia con id " + id + " no encontrada.";
                return result;
            }
            Materia m = opt.get();
            m.setAciva(activa);
            iMateriaRepository.save(m);

            result.correct = true;
            result.status = 200;
            result.object = java.util.Map.of("idmateria", m.getIdmateria(), "aciva", m.getAciva());
        } catch (Exception ex) {
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
            result.correct = false;
            result.status = 500;
        }
        return result;
    }

}
