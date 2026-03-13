package com.joaomonteiro.media1;

import java.io.IOException;
import java.util.Scanner;

/**
 * IMPORTANT:
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {

    public static void main(String[] args) throws IOException {

        double notaA, notaB;
        double pesoA = 3.5 , pesoB = 7.5;
        Scanner sc = new Scanner(System.in);

        notaA = sc.nextDouble();
        notaB = sc.nextDouble();

        double somaPesos = pesoA + pesoB;
        double mediaP = ((notaA * pesoA) + (notaB * pesoB)) / somaPesos;

        System.out.printf("MEDIA = %.5f\n", mediaP );
    }

}