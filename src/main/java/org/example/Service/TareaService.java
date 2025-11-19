package org.example.Service;

import org.example.Model.Prioridad;
import org.example.Model.Tarea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaService {
    private final TareaRepository tareaRepository;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.nombre}")
    private String appNombre;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    @Autowired
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Tarea agregarTarea(String descripcion, Prioridad prioridad) {
        if (tareaRepository.obtenerTodas().size() >= maxTareas) {
            throw new RuntimeException("Límite de tareas alcanzado");
        }
        Tarea tarea = new Tarea();
        tarea.setDescripcion(descripcion);
        tarea.setPrioridad(prioridad);
        tarea.setCompletada(false);
        return tareaRepository.guardar(tarea);
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.obtenerTodas();
    }

    public List<Tarea> listarPendientes() {
        return tareaRepository.obtenerTodas().stream()
                .filter(t -> !t.isCompletada())
                .toList();
    }

    public List<Tarea> listarCompletadas() {
        return tareaRepository.obtenerTodas().stream()
                .filter(Tarea::isCompletada)
                .toList();
    }

    public void marcarComoCompletada(Long id) {
        Optional<Tarea> tareaOpt = tareaRepository.buscarPorId(id);
        tareaOpt.ifPresent(t -> t.setCompletada(true));
    }

    public String obtenerEstadisticas() {
        List<Tarea> tareas = tareaRepository.obtenerTodas();
        long total = tareas.size();
        long completadas = tareas.stream().filter(Tarea::isCompletada).count();
        long pendientes = total - completadas;
        return String.format("Total: %d, Completadas: %d, Pendientes: %d", total, completadas, pendientes);
    }

    public void imprimirConfiguracion() {
        System.out.println("Configuración actual:");
        System.out.println("Nombre de la app: " + appNombre);
        System.out.println("Máximo de tareas: " + maxTareas);
        System.out.println("Mostrar estadísticas: " + mostrarEstadisticas);
    }
}