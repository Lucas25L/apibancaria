package com.apibancaria.factory.creators;

import com.fasterxml.jackson.databind.JsonNode;
import com.apibancaria.factory.JsonNodeUtils;
import com.apibancaria.factory.MovimientoCreator;
import com.apibancaria.modelo.movimientos.AcreditacionHaberes;
import com.apibancaria.modelo.movimientos.Movimiento;

/**
 * Creador de objetos {@link AcreditacionHaberes}.
 * Se encarga de construir una acreditación de haberes
 * a partir de un nodo del archivo JSON.
 *
 * @author Lucas Ariel López
 */
public class AcreditacionHaberesCreator implements MovimientoCreator {

    @Override
    public Movimiento crear(JsonNode node) {

        return new AcreditacionHaberes(
                JsonNodeUtils.getInt(node, "id"),
                JsonNodeUtils.getTipoMovimiento(node),
                JsonNodeUtils.getDouble(node, "monto"),
                JsonNodeUtils.getString(node, "moneda"),
                JsonNodeUtils.getLocalDate(node, "fecha"),
                JsonNodeUtils.getString(node, "descripcion"),
                JsonNodeUtils.getEstadoMovimiento(node),
                JsonNodeUtils.getString(node, "cuitEmpleador")
        );
    }
}