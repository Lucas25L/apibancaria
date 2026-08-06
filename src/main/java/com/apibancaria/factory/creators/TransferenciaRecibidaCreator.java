package com.apibancaria.factory.creators;

import com.fasterxml.jackson.databind.JsonNode;
import com.apibancaria.factory.JsonNodeUtils;
import com.apibancaria.factory.MovimientoCreator;
import com.apibancaria.modelo.movimientos.Movimiento;
import com.apibancaria.modelo.movimientos.TransferenciaRecibida;

/**
 * Creador de objetos {@link TransferenciaRecibida}.
 * Se encarga de construir una transferencia recibida
 * a partir de un nodo del archivo JSON.
 *
 * @author Lucas Ariel López
 */
public class TransferenciaRecibidaCreator implements MovimientoCreator {

    @Override
    public Movimiento crear(JsonNode node) {

        return new TransferenciaRecibida(
                JsonNodeUtils.getInt(node, "id"),
                JsonNodeUtils.getTipoMovimiento(node),
                JsonNodeUtils.getDouble(node, "monto"),
                JsonNodeUtils.getString(node, "moneda"),
                JsonNodeUtils.getLocalDate(node, "fecha"),
                JsonNodeUtils.getString(node, "descripcion"),
                JsonNodeUtils.getEstadoMovimiento(node),
                JsonNodeUtils.getString(node, "cuentaOrigen"),
                JsonNodeUtils.getString(node, "titularOrigen"),
                JsonNodeUtils.getString(node, "idBancoOrigen"),
                JsonNodeUtils.getString(node, "cuentaDestino"),
                JsonNodeUtils.getString(node, "titularDestino"),
                JsonNodeUtils.getString(node, "idBancoDestino")
        );
    }
}