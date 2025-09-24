package com.mycompany.juego;
public class JuegoAdivinaPar extends JuegoAdivinaNumero {

    public JuegoAdivinaPar(int numeroDeVidas, int record) {
        super(numeroDeVidas, record);
    }

    public boolean validaNumero(int numero) {
        if (numero >= 0 && numero <= 10 && numero % 2 == 0) {
            return true;
        } else {
            System.out.println("Introduzca un numero par");
            return false;
        }
    }
}
