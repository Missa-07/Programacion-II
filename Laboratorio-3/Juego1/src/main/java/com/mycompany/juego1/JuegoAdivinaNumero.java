package com.mycompany.juego1;
import java.util.Random;
import java.util.Scanner;

public class JuegoAdivinaNumero extends Juego1 {
    private int numeroAAdivinar;
    private Scanner sc = new Scanner(System.in);

    public JuegoAdivinaNumero(int numeroDeVidas, int record) {
        super(numeroDeVidas, record);
        this.numeroAAdivinar = new Random().nextInt(11); // 0 a 10
    }

    public void juega() {
        reiniciaPartida();
        numeroAAdivinar = new Random().nextInt(11);

        while (true) {
            System.out.println("Adivina el número entre el 0 y el 10");
            int jugar = sc.nextInt();

            if (jugar == numeroAAdivinar) {
                System.out.println("¡Acertaste!");
                actualizaRecord();
                break;
            } else {
                System.out.println("Fallaste :(");

                if (!quitaVida()) {
                    System.out.println("No tienes más vidas");
                    break;
                }

                if (jugar < numeroAAdivinar) {
                    System.out.println("El número a adivinar es mayor.");
                } else {
                    System.out.println("El número a adivinar es menor.");
                }
            }
        }
    }
}
