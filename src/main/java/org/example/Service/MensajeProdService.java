package org.example.Service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class MensajeProdService implements MensajeService {
    @Override
    public void mostrarBienvenida() {
        System.out.println("Bienvenido al modo PROD. Sistema operativo.");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Sesión finalizada. Adiós.");
    }
}
