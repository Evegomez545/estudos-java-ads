/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.somador;
import java.util.Scanner;
/**
 *
 * @author evygo
 */
public class Somador {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num = teclado.nextInt();
        int s = 0;
        do {
            System.out.println("Digite um número: ");
            num = teclado.nextInt();
            s += num;
            
            
        } while ( s <50 );
        System.out.println("Soma Finalizada! " + s);
        
    }
}
