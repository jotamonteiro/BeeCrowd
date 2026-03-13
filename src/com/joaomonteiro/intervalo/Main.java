package com.joaomonteiro.intervalo;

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

        Scanner sc = new Scanner(System.in);
        double valor = sc.nextDouble();

        if (0 <= valor && valor <= 25){
            System.out.println("Intervalo [0,25]");
        } else if (25 < valor && valor <= 50){
            System.out.println("Intervalo (25,50]");
        }  else if (50 < valor && valor <= 75){
            System.out.println("Intervalo (50,75]");
        }   else if (75 < valor && valor <= 100){
            System.out.println("Intervalo (75,100]");
        } else {
            System.out.println("Fora de Intervalo");
        }
    }

}
