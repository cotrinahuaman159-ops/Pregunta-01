package com.softer.pregunta_01.reserva;

public class Reserva {

    public String validarHabitacion(String habitacion) {
        if (habitacion == null || !habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "Habitación válida";
    }
}

