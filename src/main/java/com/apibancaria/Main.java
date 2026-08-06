package com.apibancaria;

import com.apibancaria.modelo.movimientos.Movimiento;
import com.apibancaria.servicio.MovimientosService;

import java.io.IOException;
import java.util.List;

/**
 * Punto de entrada de la aplicación.
 * Permite cargar los movimientos bancarios desde el archivo JSON
 * y verificar el correcto funcionamiento del sistema.
 *
 * @author Lucas Ariel López
 */
public class Main {

    public static void main(String[] args) {

        MovimientosService service = new MovimientosService();

        try {

            List<Movimiento> movimientos = service.obtenerMovimientos();

            movimientos.forEach(System.out::println);

            System.out.println();
            System.out.println("Total de movimientos: " + movimientos.size());

        } catch (IOException e) {

            System.err.println("Error al leer el archivo de movimientos.");
            e.printStackTrace();

        }
    }
}