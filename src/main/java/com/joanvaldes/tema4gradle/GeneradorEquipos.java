package com.joanvaldes.tema4gradle;

import net.datafaker.Faker;
import java.util.Random;

/**
 * Genera equipos con 11 jugadores usando DataFaker.
 */
public class GeneradorEquipos {

    private static final Random random = new Random();
    private static final Faker faker = new Faker();

    /**
     * Crea un equipo con 11 jugadores aleatorios.
     *
     * @param nombre nombre del equipo
     * @return equipo generado
     */
    public static Equipo crearEquipo(String nombre) {

        Jugador[] jugadores = new Jugador[11];

        for (int i = 0; i < 11; i++) {

            String nombreJ = faker.name().firstName();
            String apellidoJ = faker.name().lastName();

            jugadores[i] = new Jugador(
                    i, // dorsal
                    nombreJ,
                    apellidoJ,
                    random.nextInt(101), // portero
                    random.nextInt(101), // defensa
                    random.nextInt(101), // regate
                    random.nextInt(101), // pase
                    random.nextInt(101)  // tiro
            );
        }

        return new Equipo(nombre, jugadores);
    }
}
