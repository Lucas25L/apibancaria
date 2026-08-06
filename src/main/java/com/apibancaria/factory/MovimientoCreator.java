package com.apibancaria.factory;

import com.fasterxml.jackson.databind.JsonNode;
import com.apibancaria.modelo.movimientos.Movimiento;

/**
 * Define el contrato para la creación de movimientos bancarios
 * a partir de un nodo del archivo JSON.
 *
 * <p>Cada implementación conoce cómo construir un tipo específico
 * de {@link Movimiento}, encapsulando la lógica de creación y
 * permitiendo que la fábrica delegue esta responsabilidad mediante
 * polimorfismo.</p>
 *
 * @author Lucas Ariel López
 */
public interface MovimientoCreator {

    /**
     * Construye un movimiento concreto a partir de un nodo JSON.
     *
     * @param node Nodo que contiene la información del movimiento.
     * @return Instancia concreta de {@link Movimiento}.
     */
    Movimiento crear(JsonNode node);

}