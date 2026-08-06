package com.apibancaria.modelo.movimientos;

import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;
import java.time.LocalDate;

/**
 * Clase base para todos los movimientos bancarios.
 * Contiene los atributos y comportamientos comunes a cualquier
 * operación realizada sobre una cuenta bancaria.
 * Las clases derivadas deberán indicar si representan un crédito
 * o un débito e implementar la lógica necesaria para determinar
 * si un titular participa en el movimiento.
 *
 * @author Lucas Ariel López
 */
public abstract class Movimiento {

    // ATRIBUTOS
    private final int id;
    private final TipoMovimiento tipo;
    private final double monto;
    private final String moneda;
    private final LocalDate fecha;
    private final String descripcion;
    private final EstadoMovimiento estado;

    // CONSTRUCTOR
    public Movimiento(
            int id,
            TipoMovimiento tipo,
            double monto,
            String moneda,
            LocalDate fecha,
            String descripcion,
            EstadoMovimiento estado) {

        this.id = id;
        this.tipo = tipo;
        this.monto = monto;
        this.moneda = moneda;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public double getMonto() {
        return monto;
    }

    public String getMoneda() {
        return moneda;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public EstadoMovimiento getEstado() {
        return estado;
    }

    // MÉTODOS ABSTRACTOS

    /**
     * Indica si el movimiento representa un crédito para la cuenta.
     *
     * @return true si es un crédito; false en caso contrario.
     */
    public abstract boolean esCredito();

    /**
     * Indica si el movimiento representa un débito para la cuenta.
     *
     * @return true si es un débito; false en caso contrario.
     */
    public abstract boolean esDebito();

    /**
     * Indica si el titular indicado participa en el movimiento.
     *
     * @param titular Nombre del titular a buscar.
     * @return true si el titular participa en el movimiento.
     */
    public abstract boolean involucraTitular(String titular);

    @Override
    public String toString() {
        return "Movimiento{"
                + "id=" + id
                + ", tipo=" + tipo
                + ", monto=" + monto
                + ", moneda='" + moneda + '\''
                + ", fecha=" + fecha
                + ", descripcion='" + descripcion + '\''
                + ", estado=" + estado
                + '}';
    }
}