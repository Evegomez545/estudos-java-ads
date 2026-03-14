/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadetestehabito;

import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class AtividadeTesteHabito {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("-=-=-=Semaforo de Produtividade-=-=-=");
        
        System.out.println("Quantos minutos estudou hoje? ");
        int meta = teclado.nextInt();
        
        if (meta >= 60) {
            System.out.println("Meta batida! Parabéns!");
        } else {
            System.out.println("Faltam apenas um pouco mais, continue firme");
        }
        
    }
}
