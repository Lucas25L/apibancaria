package com.apibancaria.modelo.personas;

import java.time.LocalDate;

/**
 * Representa al ejecutivo asignado a una cuenta bancaria.
 * Hereda los datos personales de Persona e incorpora
 * información laboral.
 *
 * @author Lucas Ariel López
 */
public class Ejecutivo extends Persona {

    // ATRIBUTOS
    private final String legajo;
    private final String sector;
    private final String sucursal;

    // CONSTRUCTOR
    public Ejecutivo(
            String dni,
            String nombre,
            String apellido,
            LocalDate fechaNacimiento,
            String email,
            String telefono,
            String legajo,
            String sector,
            String sucursal) {

        super(
                dni,
                nombre,
                apellido,
                fechaNacimiento,
                email,
                telefono);

        this.legajo = legajo;
        this.sector = sector;
        this.sucursal = sucursal;
    }

    // GETTERS
    public String getLegajo() {
        return legajo;
    }

    public String getSector() {
        return sector;
    }

    public String getSucursal() {
        return sucursal;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", legajo='" + legajo + '\''
                + ", sector='" + sector + '\''
                + ", sucursal='" + sucursal + '\'';
    }

}