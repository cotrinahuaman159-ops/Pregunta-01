package com.softer.pregunta_01.reserva;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ReservaTest {

    @Test
    void shouldRejectRoomWithIncorrectFormat() {
        Reserva reserva = new Reserva();

        String resultado = reserva.validarHabitacion("456");

        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void shouldRejectNameWithFewerThanFourCharacters() {
        Reserva reserva = new Reserva();

        String resultado = reserva.validarNombre("Ana");

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

    @Test
    void mustRejectPreviousDateToCurrentDate() {
        Reserva reserva = new Reserva();

        String resultado = reserva.validarFecha(
                java.time.LocalDate.now().minusDays(1)
        );

        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void shouldRejectEmptyRoom() {
        Reserva reserva = new Reserva();

        String resultado = reserva.validarHabitacion("");

        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void shouldRegisterReservationWithValidData() {
        Reserva reserva = new Reserva();

        String resultado = reserva.validarReserva(
                "101",
                "Carlos",
                java.time.LocalDate.now().plusDays(1)
        );

        assertEquals("El registro ha sido exitoso", resultado);
    }

}
