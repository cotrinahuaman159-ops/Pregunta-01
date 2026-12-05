
package com.softer.pregunta_01.reserva;

import java.time.LocalDate;

public class Reserva {

    private static final String ERROR_CAMPOS =
            "Debe ingresar los datos requeridos";

    private static final String ERROR_HABITACION =
            "Ingrese una habitación valida";

    private static final String ERROR_NOMBRE =
            "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";

    private static final String ERROR_FECHA =
            "Debe ingresar una fecha valida";

    private boolean habitacionValida(String habitacion) {
        return habitacion != null && habitacion.matches("[123][0-9]{2}");
    }

    private boolean nombreValido(String nombre) {
        return nombre != null && nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}");
    }

    private boolean fechaValida(LocalDate fecha) {
        return fecha != null && fecha.isAfter(LocalDate.now());
    }

    public String validarHabitacion(String habitacion) {
        if (habitacion == null || habitacion.isBlank()) {
            return ERROR_CAMPOS;
        }

        return habitacionValida(habitacion)
                ? "Habitación válida"
                : ERROR_HABITACION;
    }

    public String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return ERROR_CAMPOS;
        }

        return nombreValido(nombre) ? "Nombre válido" : ERROR_NOMBRE;
    }

    public String validarFecha(LocalDate fecha) {
        if (fecha == null) {
            return ERROR_CAMPOS;
        }

        return fechaValida(fecha) ? "Fecha válida" : ERROR_FECHA;
    }

    public String validarReserva(String habitacion, String nombre, LocalDate fecha) {
        if (habitacion == null || habitacion.isBlank()
                || nombre == null || nombre.isBlank()
                || fecha == null) {
            return ERROR_CAMPOS;
        }

        if (!habitacionValida(habitacion)) {
            return ERROR_HABITACION;
        }

        if (!nombreValido(nombre)) {
            return ERROR_NOMBRE;
        }

        if (!fechaValida(fecha)) {
            return ERROR_FECHA;
        }

        return "El registro ha sido exitoso";
    }
}

