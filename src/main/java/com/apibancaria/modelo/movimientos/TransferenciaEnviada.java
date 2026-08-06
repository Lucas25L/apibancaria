package com.apibancaria.modelo.movimientos;

import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;
import java.time.LocalDate;

/**
 * Representa una transferencia enviada desde la cuenta bancaria.
 * Este movimiento constituye un débito para la cuenta.
 *
 * @author Lucas Ariel López
 */
public class TransferenciaEnviada extends Transferencia {

    // CONSTRUCTOR
    public TransferenciaEnviada(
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
        return false;
    }

    @Override
    public boolean esDebito() {
        return true;
    }

}