package com.apibancaria.modelo.movimientos;

import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;
import java.time.LocalDate;

/**
 * Representa una compra realizada con tarjeta de débito.
 * Este movimiento constituye un débito para la cuenta bancaria.
 *
 * @author Lucas Ariel López
 */
public class CompraDebito extends Movimiento {

    // ATRIBUTOS
    private final String comercio;
    private final String nroTarjeta;

    // CONSTRUCTOR
    public CompraDebito(
            int id,
            TipoMovimiento tipo,
            double monto,
            String moneda,
            LocalDate fecha,
            String descripcion,
            EstadoMovimiento estado,
            String comercio,
            String nroTarjeta) {

        super(id, tipo, monto, moneda, fecha, descripcion, estado);

        this.comercio = comercio;
        this.nroTarjeta = nroTarjeta;
    }

    // GETTERS
    public String getComercio() {
        return comercio;
    }

    public String getNroTarjeta() {
        return nroTarjeta;
    }

    @Override
    public boolean esCredito() {
        return false;
    }

    @Override
    public boolean esDebito() {
        return true;
    }

    @Override
    public boolean involucraTitular(String titular) {
        return false;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", comercio='" + comercio + '\''
                + ", nroTarjeta='" + nroTarjeta + '\'';
    }

}