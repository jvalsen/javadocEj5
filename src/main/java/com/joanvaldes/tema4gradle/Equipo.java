package com.joanvaldes.tema4gradle;
/**
 * Representa un equipo de fútbol con 11 jugadores.
 */
public class Equipo {

    /** Nombre del equipo. */
    private String nombre;

    /** Lista de jugadores. */
    private Jugador[] jugadores;

    /** Goles marcados en el partido. */
    private int goles;

    /**
     * Crea un equipo con nombre y jugadores.
     *
     * @param nombre nombre del equipo
     * @param jugadores array de 11 jugadores
     */
    public Equipo(String nombre, Jugador[] jugadores) {
        this.nombre = nombre;
        this.jugadores = jugadores;
        this.goles = 0;
    }

    public Jugador getJugador(int indice) {
        return jugadores[indice];
    }

    public void marcarGol() {
        goles++;
    }

    public int getGoles() {
        return goles;
    }

    public String getNombre() {
        return nombre;
    }
}
