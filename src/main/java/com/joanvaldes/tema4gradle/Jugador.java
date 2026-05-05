package com.joanvaldes.tema4gradle;

/**
 * Representa a un jugador de fútbol con estadísticas básicas.
 */
public class Jugador {

    /** Dorsal del jugador. */
    private int dorsal;

    /** Nombre del jugador. */
    private String nombre;

    /** Apellidos del jugador. */
    private String apellidos;

    /** Habilidad como portero (0-100). */
    private int portero;

    /** Habilidad defensiva (0-100). */
    private int defensa;

    /** Habilidad de regate (0-100). */
    private int regate;

    /** Habilidad de pase (0-100). */
    private int pase;

    /** Habilidad de tiro (0-100). */
    private int tiro;

    /**
     * Crea un jugador con todas sus estadísticas.
     *
     * @param dorsal número del jugador
     * @param nombre nombre
     * @param apellidos apellidos
     * @param portero habilidad de portero
     * @param defensa habilidad defensiva
     * @param regate habilidad de regate
     * @param pase habilidad de pase
     * @param tiro habilidad de tiro
     */
    public Jugador(int dorsal, String nombre, String apellidos,
                   int portero, int defensa, int regate, int pase, int tiro) {
        this.dorsal = dorsal;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.portero = portero;
        this.defensa = defensa;
        this.regate = regate;
        this.pase = pase;
        this.tiro = tiro;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    public int getPortero() { return portero; }
    public int getDefensa() { return defensa; }
    public int getRegate() { return regate; }
    public int getPase() { return pase; }
    public int getTiro() { return tiro; }
}
