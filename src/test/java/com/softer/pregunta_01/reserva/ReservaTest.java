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
    void debeRechazarNombreConMenosDeCuatroCaracteres() {
        Reserva reserva = new Reserva();

        String resultado = reserva.validarNombre("Ana");

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

}
