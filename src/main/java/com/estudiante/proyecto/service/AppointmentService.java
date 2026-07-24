package com.estudiante.proyecto.service;

import com.estudiante.proyecto.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Collections;

@Service
public class AppointmentService {

    private final Flux<Appointment> appointments;

    public AppointmentService() {
        appointments = Flux.just(
                new Appointment("A1", "Juan Perez", "Cardiologia", 100.0, Arrays.asList("juan@test.com")),
                new Appointment("A2", "Maria Lopez", "Pediatria", 80.0, Arrays.asList("maria@test.com")),
                new Appointment("A3", "Pedro Picapiedra", "Traumatologia", 120.0, Arrays.asList("pedro@test.com")),
                new Appointment("A4", "Sin Costo", "General", 0.0, Arrays.asList("free@test.com")),
                new Appointment("A5", "Sin Email", "Dermatologia", 50.0, Collections.emptyList())
        );
    }

    public Flux<Appointment> getValidAppointments() {
        return appointments
                .filter(app -> app.getCostUsd() != null && app.getCostUsd() > 0 && app.getNotifyEmails() != null && !app.getNotifyEmails().isEmpty())
                .map(app -> new Appointment(app.getId(), app.getPatientName(), app.getSpecialty() != null ? app.getSpecialty().toUpperCase() : null, app.getCostUsd(), app.getNotifyEmails()))
                .defaultIfEmpty(new Appointment("GEN-001", "Generico", "GENERAL", 1.0, Arrays.asList("generico@test.com")));
    }

    public Mono<Appointment> findById(String id) {
        return appointments
                .filter(app -> app.getId().equals(id))
                .next()
                .switchIfEmpty(Mono.error(new RuntimeException("Cita no encontrada")));
    }
}
