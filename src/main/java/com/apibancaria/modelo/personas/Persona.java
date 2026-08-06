package com.apibancaria.modelo.personas;

import java.time.LocalDate;

/**
 * Clase base que representa a una persona del sistema bancario.
 * Contiene la información común tanto para titulares como para
 * ejecutivos de cuenta.
 *
 * @author Lucas Ariel López
 */
public abstract class Persona {

    // ATRIBUTOS
    private final String dni;
    private final String nombre;
    private final String apellido;
    private final LocalDate fechaNacimiento;
    private final String email;
    private final String telefono;

    // CONSTRUCTOR
    public Persona(
            String dni,
            String nombre,
            String apellido,
            LocalDate fechaNacimiento,
            String email,
            String telefono) {

        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.email = email;
        this.telefono = telefono;
    }

    // GETTERS
    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "Persona{"
                + "dni='" + dni + '\''
                + ", nombre='" + nombre + '\''
                + ", apellido='" + apellido + '\''
                + ", fechaNacimiento=" + fechaNacimiento
                + ", email='" + email + '\''
                + ", telefono='" + telefono + '\''
                + '}';
    }

}