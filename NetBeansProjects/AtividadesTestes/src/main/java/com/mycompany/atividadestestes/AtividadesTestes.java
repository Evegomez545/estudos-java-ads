/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadestestes;

import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class AtividadesTestes {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Qual a temperatura em C?");
        float n1 = teclado.nextFloat();
        System.out.println("A temperatura e " + n1);
        if (n1 > 25) {
            
            System.out.println("Alerta! Temperatura acima do limite permitido!");
        }
        
        
    }
}
