package com.joanvaldes.tema4gradle;

/**
 * Representa la pelota y quién la posee.
 */
public class Pelota {

    /** Equipo que tiene la posesión. */
    private Equipo equipo;

    /** Índice del jugador que la posee (0..10). */
    private int indice;

    /**
     * Crea una pelota con equipo e índice inicial.
     *
     * @param equipo equipo en posesión
     * @param indice índice del jugador
     */
    public Pelota(Equipo equipo, int indice) {
        this.equipo = equipo;
        this.indice = indice;
    }

    public Equipo getEquipo() { return equipo; }
    public int getIndice() { return indice; }

    public void avanzar() { indice++; }

    public void cambiarEquipo(Equipo nuevo) {
        equipo = nuevo;
        indice = 0;
    }
}
