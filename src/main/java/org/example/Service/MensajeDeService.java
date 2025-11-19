package org.example.Service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDeService implements MensajeService {
    @Override
    public void mostrarBienvenida() {
        System.out.println("¡Bienvenido al modo DEV! Aquí puedes probar todas las funcionalidades.");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("¡Hasta luego! No olvides probar todas las funciones en desarrollo.");
    }
}
