package com.joaomonteiro.lanche;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int opcao = sc.nextInt();
        int quant = sc.nextInt();

        double valor = 0;

        switch (opcao) {
            case 1: valor = 4.00; break;
            case 2: valor = 4.50; break;
            case 3: valor = 5.00; break;
            case 4: valor = 2.00; break;
            case 5: valor = 1.50; break;
        }

        System.out.printf("Total: R$ %.2f\n", valor * quant);

        sc.close();
    }
}