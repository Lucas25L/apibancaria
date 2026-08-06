package com.apibancaria.modelo.personas;

import com.apibancaria.modelo.enums.CategoriaCliente;

import java.time.LocalDate;

/**
 * Representa al titular de una cuenta bancaria.
 * Hereda los datos personales de Persona e incorpora
 * información propia del cliente.
 *
 * @author Lucas Ariel López
 */
public class Titular extends Persona {

    // ATRIBUTOS
    private final LocalDate fechaAltaCliente;
    private final CategoriaCliente categoriaCliente;

    // CONSTRUCTOR
    public Titular(
            String dni,
            String nombre,
            String apellido,
            LocalDate fechaNacimiento,
            String email,
            String telefono,
            LocalDate fechaAltaCliente,
            CategoriaCliente categoriaCliente) {

        super(
                dni,
                nombre,
                apellido,
                fechaNacimiento,
                email,
                telefono);

        this.fechaAltaCliente = fechaAltaCliente;
        this.categoriaCliente = categoriaCliente;
    }

    // GETTERS
    public LocalDate getFechaAltaCliente() {
        return fechaAltaCliente;
    }

    public CategoriaCliente getCategoriaCliente() {
        return categoriaCliente;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", fechaAltaCliente=" + fechaAltaCliente
                + ", categoriaCliente='" + categoriaCliente + '\'';
    }

}