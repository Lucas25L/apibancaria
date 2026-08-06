package com.apibancaria.modelo.movimientos;

import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;
import java.time.LocalDate;

/**
 * Representa una transferencia recibida por la cuenta bancaria.
 * Este movimiento constituye un crédito para la cuenta.
 *
 * @author Lucas Ariel López
 */
public class TransferenciaRecibida extends Transferencia {

    // CONSTRUCTOR
    public TransferenciaRecibida(
            int id,
            TipoMovimiento tipo,
            double monto,
            String moneda,
            LocalDate fecha,
            String descripcion,
            EstadoMovimiento estado,
            String cuentaOrigen,
            String titularOrigen,
            String idBancoOrigen,
            String cuentaDestino,
            String titularDestino,
            String idBancoDestino) {

        super(
                id,
                tipo,
                monto,
                moneda,
                fecha,
                descripcion,
                estado,
                cuentaOrigen,
                titularOrigen,
                idBancoOrigen,
                cuentaDestino,
                titularDestino,
                idBancoDestino);
    }

    @Override
    public boolean esCredito() {
        return true;
    }

    @Override
    public boolean esDebito() {
        return false;
    }

}