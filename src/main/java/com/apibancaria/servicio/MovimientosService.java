package com.apibancaria.servicio;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.apibancaria.factory.MovimientoFactory;
import com.apibancaria.modelo.movimientos.Movimiento;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio responsable de cargar los movimientos bancarios desde
 * el archivo {@code movimientos.json}.
 *
 * <p>Su única responsabilidad es leer el archivo, recorrer su contenido
 * y delegar la creación de cada movimiento a {@link MovimientoFactory}.
 * De esta manera, el servicio permanece desacoplado de las clases
 * concretas que representan cada tipo de movimiento.</p>
 *
 * @author Lucas Ariel López
 */
public class MovimientosService {

    // ATRIBUTOS
    private final ObjectMapper objectMapper;
    private final MovimientoFactory movimientoFactory;

    // CONSTRUCTOR
    public MovimientosService() {
        this.objectMapper = new ObjectMapper();
        this.movimientoFactory = new MovimientoFactory();
    }

    /**
     * Lee el archivo {@code movimientos.json} y construye la colección
     * de movimientos bancarios.
     *
     * @return Lista de movimientos cargados desde el archivo JSON.
     * @throws IOException Si ocurre un error durante la lectura
     *                     o el procesamiento del archivo.
     * @throws IllegalArgumentException Si el archivo no existe.
     */
    public List<Movimiento> obtenerMovimientos() throws IOException {

        List<Movimiento> movimientos = new ArrayList<>();

        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("movimientos.json");

        if (inputStream == null) {
            throw new IllegalArgumentException(
                    "No se encontró el archivo movimientos.json");
        }

        JsonNode root = objectMapper.readTree(inputStream);

        for (JsonNode node : root) {
            movimientos.add(movimientoFactory.crear(node));
        }

        return movimientos;
    }
}