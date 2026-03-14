/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadetesteidade;

import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class AtividadeTesteIdade {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Qual a sua idade: ");
        int idade = teclado.nextInt();
        if (idade>= 18){
            
            System.out.println("Candidato apto para prosseguir com a inscrição");
        }
        
    }
}
