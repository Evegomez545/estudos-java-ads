/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadetestesaldo;

import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class AtividadeTesteSaldo {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        System.out.print("Dinheiro guardado: ");
        float saldo = teclado.nextFloat();
        System.out.print("Retirar: ");
        float retirar = teclado.nextFloat();
        
        if (saldo >= retirar) {
            System.out.println("Saque autorizado. Retire o dinheiro");  
            
           
        }
    }
}
