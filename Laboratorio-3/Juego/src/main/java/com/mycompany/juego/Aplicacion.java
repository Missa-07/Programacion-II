package com.mycompany.juego;
public class Aplicacion {
    public static void main(String[] args) {
        JuegoAdivinaNumero juego1 = new JuegoAdivinaNumero(3, 0);
        JuegoAdivinaPar juego2 = new JuegoAdivinaPar(3, 0);
        JuegoAdivinaImpar juego3 = new JuegoAdivinaImpar(3, 0);

        System.out.println("Comenzó el juego Adivina Número:");
        juego1.juega();

        System.out.println("Adivina Par:");
        juego2.juega();

        System.out.println("Adivina Impar:");
        juego3.juega();
    }
}
