package com.joanvaldes.tema4gradle;

/**
 * Genera mensajes narrativos del partido.
 */
public class Narrador {

    public void narrarPase(Jugador a, Jugador b) {
        System.out.println(a.getNombreCompleto() + " combina con " + b.getNombreCompleto());
    }

    public void narrarPaseFallido(Jugador a, Jugador b) {
        System.out.println(a.getNombreCompleto() + " falla el pase y " + b.getNombreCompleto() + " recupera la pelota");
    }

    public void narrarRegate(Jugador a, Jugador b) {
        System.out.println(a.getNombreCompleto() + " supera a " + b.getNombreCompleto() + " con un regate");
    }

    public void narrarRegateFallido(Jugador a, Jugador b) {
        System.out.println(a.getNombreCompleto() + " pierde el balón ante " + b.getNombreCompleto());
    }

    public void narrarTiro(Jugador a) {
        System.out.println(a.getNombreCompleto() + " dispara...");
    }

    public void narrarParada(Jugador portero) {
        System.out.println(portero.getNombreCompleto() + " detiene el disparo");
    }

    public void narrarGol(Jugador a) {
        System.out.println("¡GOL de " + a.getNombreCompleto() + "!");
    }

    public void narrarResultado(Equipo a, Equipo b) {
        System.out.println("Resultado final: " + a.getNombre() + " " + a.getGoles() +
                " - " + b.getGoles() + " " + b.getNombre());
    }
}
