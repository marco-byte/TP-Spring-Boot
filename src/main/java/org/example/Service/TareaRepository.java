package org.example.Service;
import org.example.Model.Prioridad;
import org.example.Model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {
    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);

    public TareaRepository() {
        tareas.add(new Tarea(contador.getAndIncrement(), "Hacer la compra", false, Prioridad.ALTA));
        tareas.add(new Tarea(contador.getAndIncrement(), "Estudiar para el examen", false, Prioridad.MEDIA));
        tareas.add(new Tarea(contador.getAndIncrement(), "Llamar al médico", false, Prioridad.BAJA));
    }

    public Tarea guardar(Tarea tarea) {
        tarea.setId(contador.getAndIncrement());
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas);
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public boolean eliminarPorId(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }
}