package org.example.Service;

import org.example.Model.Prioridad;
import org.example.Service.MensajeService;
import org.example.Service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner {
    private final TareaService tareaService;
    private final MensajeService mensajeService;

    public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Override
    public void run(String... args) {
        mensajeService.mostrarBienvenida();
        tareaService.imprimirConfiguracion();

        System.out.println("\n--- Tareas iniciales ---");
        tareaService.listarTodas().forEach(System.out::println);

        System.out.println("\n--- Agregar tarea ---");
        tareaService.agregarTarea("Nueva tarea de prueba", Prioridad.BAJA);

        System.out.println("\n--- Tareas pendientes ---");
        tareaService.listarPendientes().forEach(System.out::println);

        System.out.println("\n--- Marcar tarea como completada ---");
        tareaService.marcarComoCompletada(1L);

        System.out.println("\n--- Estadísticas ---");
        System.out.println(tareaService.obtenerEstadisticas());

        System.out.println("\n--- Tareas completadas ---");
        tareaService.listarCompletadas().forEach(System.out::println);

        mensajeService.mostrarDespedida();
    }
}
