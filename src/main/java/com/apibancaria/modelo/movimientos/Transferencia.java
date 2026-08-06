package com.apibancaria.modelo.movimientos;

import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;
import java.time.LocalDate;

/**
 * Clase base para las transferencias bancarias.
 * Contiene la información común a una transferencia, como
 * las cuentas, titulares y bancos de origen y destino.
 * Las clases derivadas definirán si la transferencia representa
 * un crédito o un débito para la cuenta.
 *
 * @author Lucas Ariel López
 */
public abstract class Transferencia extends Movimiento {

    // ATRIBUTOS
    private final String cuentaOrigen;
    private final String titularOrigen;
    private final String idBancoOrigen;

    private final String cuentaDestino;
    private final String titularDestino;
    private final String idBancoDestino;

    // CONSTRUCTOR
    public Transferencia(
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

        super(id, tipo, monto, moneda, fecha, descripcion, estado);

        this.cuentaOrigen = cuentaOrigen;
        this.titularOrigen = titularOrigen;
        this.idBancoOrigen = idBancoOrigen;
        this.cuentaDestino = cuentaDestino;
        this.titularDestino = titularDestino;
        this.idBancoDestino = idBancoDestino;
    }

    // GETTERS
    public String getCuentaOrigen() {
        return cuentaOrigen;
    }

    public String getTitularOrigen() {
        return titularOrigen;
    }

    public String getIdBancoOrigen() {
        return idBancoOrigen;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public String getTitularDestino() {
        return titularDestino;
    }

    public String getIdBancoDestino() {
        return idBancoDestino;
    }

    @Override
    public boolean involucraTitular(String titular) {

        return (titularOrigen != null
                && titularOrigen.equalsIgnoreCase(titular))
                || (titularDestino != null
                && titularDestino.equalsIgnoreCase(titular));
    }

    @Override
    public String toString() {
        return super.toString()
                + ", cuentaOrigen='" + cuentaOrigen + '\''
                + ", titularOrigen='" + titularOrigen + '\''
                + ", idBancoOrigen='" + idBancoOrigen + '\''
                + ", cuentaDestino='" + cuentaDestino + '\''
                + ", titularDestino='" + titularDestino + '\''
                + ", idBancoDestino='" + idBancoDestino + '\'';
    }

}