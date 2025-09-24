package com.mycompany.juego;
import java.util.Random;
import java.util.Scanner;

public class JuegoAdivinaNumero extends Juego {
    protected int numeroAAdivinar;
    protected Scanner sc = new Scanner(System.in);

    public JuegoAdivinaNumero(int numeroDeVidas, int record) {
        super(numeroDeVidas, record);
        this.numeroAAdivinar = new Random().nextInt(11); // 0-10
    }

    public void juega() {
        reiniciaPartida();
        numeroAAdivinar = new Random().nextInt(11);

        while (true) {
            System.out.println("Adivina el número entre el 0 y el 10");
            int jugar = sc.nextInt();

            if (!validaNumero(jugar)) {
                System.out.println("Introduce un numero válido");
                continue;
            }

            if (jugar == numeroAAdivinar) {
                System.out.println("Acertaste!");
                actualizaRecord();
                break;
            } else {
                System.out.println("Fallaste :(");

                if (!quitaVida()) {
                    System.out.println("No tienes mas vidas");
                    break;
                }

                if (jugar < numeroAAdivinar) {
                    System.out.println("El numero a adivinar es mayor.");
                } else {
                    System.out.println("El numero a adivinar es menor.");
                }
            }
        }
    }

    public boolean validaNumero(int numero) {
        return numero >= 0 && numero <= 10;
    }
}
