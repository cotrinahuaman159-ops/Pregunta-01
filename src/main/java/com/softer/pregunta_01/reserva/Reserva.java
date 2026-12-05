package com.softer.pregunta_01.reserva;

import java.time.LocalDate;

public class Reserva {

    public String validarHabitacion(String habitacion) {
        if (habitacion == null || habitacion.isBlank()) {
            return "Debe ingresar los datos requeridos";
        }

        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "Habitación válida";
    }


    public String validarNombre(String nombre) {
        if (nombre == null || !nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        return "Nombre válido";
    }

    public String validarFecha(LocalDate fecha) {
        if (fecha == null || !fecha.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "Fecha válida";
    }


    public String validarReserva(String habitacion, String nombre, LocalDate fecha) {

        if (habitacion == null || habitacion.isBlank()
                || nombre == null || nombre.isBlank()
                || fecha == null) {
            return "Debe ingresar los datos requeridos";
        }

        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!fecha.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "El registro ha sido exitoso";
    }

}

