/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.palindromos;

/**
 *
 * @author gabri
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Palindromo p = new Palindromo();

        System.out.println("=== VERIFICADOR DE PALINDROMO ===");

        System.out.print("Digite uma palavra, numero, data ou frase: ");
        String texto = entrada.nextLine();

        if (p.verificar(texto)) {
            System.out.println("E um palindromo!");
        } else {
            System.out.println("Nao e um palindromo!");
        }

        entrada.close();
    }
}
