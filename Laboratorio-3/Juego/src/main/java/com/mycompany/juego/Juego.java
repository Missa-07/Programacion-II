package com.mycompany.juego;
public class Juego {
    protected int numeroDeVidas;
    protected int record;

    public Juego(int numeroDeVidas, int record) {
        this.numeroDeVidas = numeroDeVidas;
        this.record = record;
    }

    public void reiniciaPartida() {
    }

    public void actualizaRecord() {
    }

    public boolean quitaVida() {
        numeroDeVidas--;
        System.out.println("Te quedan " + numeroDeVidas + " vidas.");

        return numeroDeVidas > 0;
    }
}

