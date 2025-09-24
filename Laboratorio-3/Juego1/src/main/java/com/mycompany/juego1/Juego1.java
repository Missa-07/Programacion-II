package com.mycompany.juego1;
public class Juego1 {
    protected int numeroDeVidas;
    protected int record;

    public Juego1(int numeroDeVidas, int record) {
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
