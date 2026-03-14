/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadetesteparimpa;

import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class AtividadeTesteParImpa {

    public static void main(String[] args) {
       Scanner teclado = new Scanner(System.in); 
       
        System.out.println("Digite um numero inteiro: ");
        int num = teclado.nextInt();
        
        if(num % 2 == 0) {
            System.out.println("PAR");
        } else {
            System.out.println("IMPAR");
        }
    }
}
