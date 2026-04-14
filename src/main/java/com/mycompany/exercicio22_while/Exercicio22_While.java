/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio22_while;

/**
 *
 * @author Luiz
 */
public class Exercicio22_While {

    public static void main(String[] args) {
        int i = 1;
        int soma = 0;
        double media;
        
        while (i <= 1000){
            soma += i;
            i++;
        }
        media = soma / 1000;
        
        System.out.println("A média aritmédica de 1 a 1000 é: " + media);
    }
}
