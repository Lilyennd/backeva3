package com.example.demo.config;

import com.example.demo.model.Evento;
import com.example.demo.model.User;
import com.example.demo.repository.EventoRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    // Se ejecuta al iniciar el servidor. Todos los datos son ficticios.
    @Bean
    CommandLineRunner cargarDatosDePrueba(UserRepository usuarios,
                                          EventoRepository eventos,
                                          PasswordEncoder encoder) {
        return args -> {
            // Los mismos 3 usuarios que la app tiene en Room (contraseña 123456)
            if (usuarios.findByCorreo("admin@syncpass.cl").isEmpty()) {
                usuarios.save(new User("Usuario Coordinador", "admin@syncpass.cl",
                        encoder.encode("123456"), "Coordinador"));
            }
            if (usuarios.findByCorreo("voluntario@syncpass.cl").isEmpty()) {
                usuarios.save(new User("Usuario Voluntario", "voluntario@syncpass.cl",
                        encoder.encode("123456"), "Voluntario"));
            }
            if (usuarios.findByCorreo("beneficiario@syncpass.cl").isEmpty()) {
                usuarios.save(new User("Usuario Beneficiario", "beneficiario@syncpass.cl",
                        encoder.encode("123456"), "Beneficiario"));
            }

            if (eventos.count() == 0) {
                eventos.save(new Evento(
                        "Trekking",
                        "Ruta guiada por el Cerro Santa Lucía...",
                        "Ruta guiada por el Cerro Santa Lucía dirigida a vecinos y estudiantes "
                                + "para fomentar el deporte al aire libre, identificando hitos históricos y "
                                + "patrimoniales del trayecto. Incluye pausas de hidratación y taller breve "
                                + "de senderismo urbano.",
                        "18/30", "Hoy • 2 hr", "18 participantes",
                        "09:00 - 10:00 hrs.", "02/12/2026",
                        -33.4410, -70.6440));

                eventos.save(new Evento(
                        "Mente activa",
                        "Desafíos lúdicos, juegos de memoria y dinámicas grupales",
                        "Desafíos lúdicos, juegos de memoria y dinámicas grupales para estimular "
                                + "la mente y fomentar la convivencia entre vecinos de distintas edades.",
                        "15/30", "Martes • 1:20 hr", "15 participantes",
                        "10:00 - 11:20 hrs.", "03/12/2026",
                        -33.4425, -70.6500));

                eventos.save(new Evento(
                        "Vida en marcha",
                        "Sesiones de ejercicio adaptado, baile y yoga suave",
                        "Sesiones de ejercicio adaptado, baile y yoga suave pensadas para "
                                + "mantener una vida activa y saludable en la comunidad.",
                        "15/30", "Viernes • 1 hr", "15 participantes",
                        "11:00 - 12:00 hrs.", "05/12/2026",
                        -33.4380, -70.6400));
            }
        };
    }
}