/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.palindromos;

/**
 *
 * @author gabri
 */

import java.util.Deque;
import java.util.ArrayDeque;

public class Palindromo {

    public boolean verificar(String texto) {

        texto = texto.toLowerCase();

        texto = texto.replace(" ", "");
        texto = texto.replace("/", "");
        texto = texto.replace("-", "");
        texto = texto.replace(".", "");
        texto = texto.replace(",", "");

        Deque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            deque.addLast(texto.charAt(i));
        }

        while (deque.size() > 1) {

            char inicio = deque.removeFirst();
            char fim = deque.removeLast();

            if (inicio != fim) {
                return false;
            }
        }

        return true;
    }
}
