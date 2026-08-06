package com.apibancaria.factory;

import com.fasterxml.jackson.databind.JsonNode;
import com.apibancaria.modelo.enums.EstadoMovimiento;
import com.apibancaria.modelo.enums.TipoMovimiento;

import java.time.LocalDate;

/**
 * Clase utilitaria que centraliza la extracción y conversión de datos
 * desde un {@link JsonNode}.
 *
 * <p>Su objetivo es evitar la duplicación de lógica de acceso al JSON
 * dentro de los distintos {@link MovimientoCreator}, proporcionando
 * métodos reutilizables para obtener valores tipados.</p>
 *
 * <p>Al concentrar estas conversiones en un único lugar se mejora la
 * mantenibilidad del código y se simplifica la implementación de los
 * distintos creadores de movimientos.</p>
 *
 * @author Lucas Ariel López
 */
public final class JsonNodeUtils {

    /**
     * Constructor privado para impedir la instanciación de esta clase
     * utilitaria.
     */
    private JsonNodeUtils() {
    }

    /**
     * Obtiene un valor entero del nodo JSON.
     *
     * @param node Nodo JSON.
     * @param campo Nombre del campo.
     * @return Valor entero.
     */
    public static int getInt(JsonNode node, String campo) {
        return node.get(campo).asInt();
    }

    /**
     * Obtiene un valor decimal del nodo JSON.
     *
     * @param node Nodo JSON.
     * @param campo Nombre del campo.
     * @return Valor decimal.
     */
    public static double getDouble(JsonNode node, String campo) {
        return node.get(campo).asDouble();
    }

    /**
     * Obtiene un valor de tipo String del nodo JSON.
     * Si el campo es nulo devuelve {@code null}.
     *
     * @param node Nodo JSON.
     * @param campo Nombre del campo.
     * @return Valor de tipo String o {@code null}.
     */
    public static String getString(JsonNode node, String campo) {
        JsonNode valor = node.get(campo);
        return (valor == null || valor.isNull()) ? null : valor.asText();
    }

    /**
     * Obtiene un valor de tipo {@link LocalDate} del nodo JSON.
     *
     * @param node Nodo JSON.
     * @param campo Nombre del campo.
     * @return Fecha correspondiente.
     */
    public static LocalDate getLocalDate(JsonNode node, String campo) {
        return LocalDate.parse(node.get(campo).asText());
    }

    /**
     * Obtiene el tipo de movimiento indicado en el nodo JSON.
     *
     * @param node Nodo JSON.
     * @return Tipo de movimiento.
     */
    public static TipoMovimiento getTipoMovimiento(JsonNode node) {
        return TipoMovimiento.valueOf(node.get("tipo").asText());
    }

    /**
     * Obtiene el estado del movimiento indicado en el nodo JSON.
     *
     * @param node Nodo JSON.
     * @return Estado del movimiento.
     */
    public static EstadoMovimiento getEstadoMovimiento(JsonNode node) {
        return EstadoMovimiento.valueOf(node.get("estado").asText());
    }
}