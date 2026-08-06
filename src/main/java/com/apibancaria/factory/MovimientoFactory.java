package com.apibancaria.factory;

import com.fasterxml.jackson.databind.JsonNode;
import com.apibancaria.factory.creators.AcreditacionHaberesCreator;
import com.apibancaria.factory.creators.CompraDebitoCreator;
import com.apibancaria.factory.creators.TransferenciaEnviadaCreator;
import com.apibancaria.factory.creators.TransferenciaRecibidaCreator;
import com.apibancaria.modelo.enums.TipoMovimiento;
import com.apibancaria.modelo.movimientos.Movimiento;

import java.util.EnumMap;
import java.util.Map;

/**
 * Fábrica responsable de crear instancias concretas de {@link Movimiento}
 * a partir de la información contenida en un nodo del archivo JSON.
 *
 * <p>La fábrica aplica el patrón Factory Method delegando la creación de cada
 * tipo de movimiento a una implementación de {@link MovimientoCreator}. De
 * esta manera evita el uso de estructuras condicionales como switch o if
 * para determinar qué objeto instanciar.</p>
 *
 * <p>Para incorporar un nuevo tipo de movimiento únicamente es necesario
 * crear un nuevo Creator y registrarlo en esta fábrica, sin modificar
 * el resto del sistema.</p>
 *
 * @author Lucas Ariel López
 */
public class MovimientoFactory {

    // ATRIBUTOS
    private final Map<TipoMovimiento, MovimientoCreator> creators;

    // CONSTRUCTOR
    public MovimientoFactory() {

        creators = new EnumMap<>(TipoMovimiento.class);
        registrarCreators();
    }

    /**
     * Registra los creadores asociados a cada tipo de movimiento.
     */
    private void registrarCreators() {

        creators.put(
                TipoMovimiento.TR_ENVIADA,
                new TransferenciaEnviadaCreator());

        creators.put(
                TipoMovimiento.TR_RECIBIDA,
                new TransferenciaRecibidaCreator());

        creators.put(
                TipoMovimiento.COMPRA_DEB,
                new CompraDebitoCreator());

        creators.put(
                TipoMovimiento.ACRE_HABERES,
                new AcreditacionHaberesCreator());
    }

    /**
     * Crea el movimiento correspondiente según el tipo indicado
     * en el nodo JSON.
     *
     * @param node Nodo del archivo JSON que representa un movimiento.
     * @return Instancia concreta de {@link Movimiento}.
     * @throws IllegalArgumentException Si no existe un Creator registrado
     *                                  para el tipo de movimiento.
     */
    public Movimiento crear(JsonNode node) {

        TipoMovimiento tipo = JsonNodeUtils.getTipoMovimiento(node);

        MovimientoCreator creator = creators.get(tipo);

        if (creator == null) {
            throw new IllegalArgumentException(
                    "No existe un Creator para el tipo: " + tipo);
        }

        return creator.crear(node);
    }
}