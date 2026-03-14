/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.condicaocompostaencadeada;

import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class CondicaoCompostaEncadeada {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Qual a sua idade: ");
        int nasc = teclado.nextInt();
        int i= 2025 - nasc;
        
        if (i <16){
            System.out.println("Não vota");
            
        } else {
           if((i>=16 && i<18) || (i>70)) {
               System.out.println("Opcional");
           } else {
               System.out.println("Obrigatório");
           }    
            
        }       
        
             
    }
}
