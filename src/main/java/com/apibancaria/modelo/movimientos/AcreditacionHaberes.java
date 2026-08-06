package com.apibancaria.modelo.movimientos;

import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;
import java.time.LocalDate;

/**
 * Representa una acreditación de haberes realizada por un empleador.
 * Este movimiento constituye un crédito para la cuenta bancaria.
 *
 * @author Lucas Ariel López
 */
public class AcreditacionHaberes extends Movimiento {

    // ATRIBUTOS
    private final String cuitEmpleador;

    // CONSTRUCTOR
    public AcreditacionHaberes(
            int id,
            TipoMovimiento tipo,
            double monto,
            String moneda,
            LocalDate fecha,
            String descripcion,
            EstadoMovimiento estado,
            String cuitEmpleador) {

        super(id, tipo, monto, moneda, fecha, descripcion, estado);

        this.cuitEmpleador = cuitEmpleador;
    }

    // GETTER
    public String getCuitEmpleador() {
        return cuitEmpleador;
    }

    @Override
    public boolean esCredito() {
        return true;
    }

    @Override
    public boolean esDebito() {
        return false;
    }

    @Override
    public boolean involucraTitular(String titular) {
        return false;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", cuitEmpleador='" + cuitEmpleador + '\'';
    }

}