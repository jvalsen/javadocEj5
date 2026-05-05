package com.joanvaldes.tema4gradle;

import java.util.Random;

/**
 * Controla el desarrollo completo de un partido de fútbol simplificado.
 * Gestiona la posesión, las acciones, el tiempo de juego y el marcador.
 *
 * @author TuNombre
 * @version 1.0
 * @since 1.0
 */
public class Partido {

    /** Equipo local. */
    private Equipo equipoA;

    /** Equipo visitante. */
    private Equipo equipoB;

    /** Pelota en juego. */
    private Pelota pelota;

    /** Narrador encargado de describir las jugadas. */
    private Narrador narrador;

    /** Generador de aleatoriedad. */
    private Random random = new Random();

    /**
     * Crea un partido entre dos equipos.
     *
     * @param equipoA equipo local
     * @param equipoB equipo visitante
     */
    public Partido(Equipo equipoA, Equipo equipoB) {
        this.equipoA = equipoA;
        this.equipoB = equipoB;
        this.narrador = new Narrador();
    }

    /**
     * Inicia el partido, controla el tiempo total (3 minutos)
     * y ejecuta acciones cada 2 segundos.
     *
     * @throws InterruptedException si ocurre un error en Thread.sleep
     */
    public void iniciar() throws InterruptedException {

        // Sorteo del saque inicial
        Equipo inicial = random.nextBoolean() ? equipoA : equipoB;
        pelota = new Pelota(inicial, 0);

        long inicio = System.currentTimeMillis();

        // 3 minutos = 180000 ms
        while (System.currentTimeMillis() - inicio < 180000) {

            ejecutarAccion();

            Thread.sleep(2000); // pausa entre jugadas
        }

        narrador.narrarResultado(equipoA, equipoB);
    }

    /**
     * Ejecuta una acción según la posición del jugador con la pelota.
     * Puede ser pase, regate o tiro.
     */
    private void ejecutarAccion() {

        Equipo eq = pelota.getEquipo();
        Equipo rival = (eq == equipoA) ? equipoB : equipoA;

        int i = pelota.getIndice();
        Jugador atacante = eq.getJugador(i);
        Jugador defensor = rival.getJugador(10 - i); // índice inverso

        // Si está en zona de tiro (índice >= 7)
        if (i >= 7) {
            tiro(atacante, rival.getJugador(0)); // portero rival
            return;
        }

        boolean puedePase = i < 10;
        boolean puedeRegate = i < 10;

        int accion = random.nextInt(puedeRegate ? 2 : 1);

        if (accion == 0 && puedePase) pase(atacante, defensor);
        else if (accion == 1 && puedeRegate) regate(atacante, defensor);
    }

    /**
     * Aplica una variación aleatoria entre -10% y +10%.
     *
     * @param valor valor base
     * @return valor modificado
     */
    private double variar(double valor) {
        double factor = 0.9 + random.nextDouble() * 0.2;
        return valor * factor;
    }

    /**
     * Intenta realizar un pase. Si falla, el rival roba la pelota.
     *
     * @param atacante jugador que pasa
     * @param defensor jugador rival
     */
    private void pase(Jugador atacante, Jugador defensor) {

        if (variar(atacante.getPase()) > variar(defensor.getDefensa())) {

            Jugador receptor = pelota.getEquipo().getJugador(pelota.getIndice() + 1);
            narrador.narrarPase(atacante, receptor);
            pelota.avanzar();

        } else {

            narrador.narrarPaseFallido(atacante, defensor);
            cambiarPosesion();
        }
    }

    /**
     * Intenta realizar un regate. Si falla, el rival roba la pelota.
     *
     * @param atacante jugador atacante
     * @param defensor jugador rival
     */
    private void regate(Jugador atacante, Jugador defensor) {

        if (variar(atacante.getRegate()) > variar(defensor.getDefensa())) {

            narrador.narrarRegate(atacante, defensor);
            pelota.avanzar();

        } else {

            narrador.narrarRegateFallido(atacante, defensor);
            cambiarPosesion();
        }
    }

    /**
     * Ejecuta un tiro a portería. Si supera al portero rival, es gol.
     *
     * @param atacante jugador que tira
     * @param portero portero rival
     */
    private void tiro(Jugador atacante, Jugador portero) {

        narrador.narrarTiro(atacante);

        int indice = pelota.getIndice();
        double tiroCalc = atacante.getTiro() * (1 - (10 - indice) * 0.10);

        if (variar(tiroCalc) > variar(portero.getPortero())) {

            narrador.narrarGol(atacante);
            pelota.getEquipo().marcarGol();
            cambiarPosesion();

        } else {

            narrador.narrarParada(portero);
            cambiarPosesion();
        }
    }

    /**
     * Cambia la posesión al equipo contrario y reinicia el índice a 0.
     */
    private void cambiarPosesion() {
        Equipo nuevo = (pelota.getEquipo() == equipoA) ? equipoB : equipoA;
        pelota.cambiarEquipo(nuevo);
    }
}
