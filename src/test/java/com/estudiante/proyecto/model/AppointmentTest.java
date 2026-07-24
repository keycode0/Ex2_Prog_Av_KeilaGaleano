package com.estudiante.proyecto.model;

import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

public class AppointmentTest {
    @Test
    public void getters_debenDevolverLoQueRecibioElConstructor() {
        List<String> emails = new ArrayList<>();
        emails.add("juan@test.com");
        Appointment appointment = new Appointment("A1", "Juan", "Cardiología", 150.0, emails);
        assertEquals("A1", appointment.getId());
        assertEquals(emails, appointment.getNotifyEmails());
    }

    @Test
    public void getNotifyEmails_copiaDefensiva_noDebeModificarseExternamente() {
        List<String> emailsOriginales = new ArrayList<>();
        emailsOriginales.add("juan@test.com");
        Appointment appointment = new Appointment("A1", "Juan", "Cardio", 100.0, emailsOriginales);
        emailsOriginales.add("hacker@test.com");
        assertEquals(1, appointment.getNotifyEmails().size());
        assertNotSame(emailsOriginales, appointment.getNotifyEmails());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void getNotifyEmails_listaSoloLectura_debeLanzarExcepcionAlModificar() {
        List<String> emailsOriginales = new ArrayList<>();
        emailsOriginales.add("juan@test.com");
        Appointment appointment = new Appointment("A1", "Juan", "Cardio", 100.0, emailsOriginales);
        appointment.getNotifyEmails().add("hacker@test.com");
    }
}
