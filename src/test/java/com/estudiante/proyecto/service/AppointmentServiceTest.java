package com.estudiante.proyecto.service;

import com.estudiante.proyecto.model.Appointment;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_debeEmitirSoloLasTresValidas() {
        AppointmentService service = new AppointmentService();
        Flux<Appointment> flujo = service.getValidAppointments();
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void findById_citaInexistente_debeTerminarEnError() {
        AppointmentService service = new AppointmentService();
        Mono<Appointment> resultado = service.findById("A99");
        StepVerifier.create(resultado)
                .expectErrorMatches(throwable -> throwable instanceof RuntimeException &&
                        throwable.getMessage().equals("Cita no encontrada"))
                .verify();
    }
}
