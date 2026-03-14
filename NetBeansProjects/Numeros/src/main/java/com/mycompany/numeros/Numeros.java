/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numeros;
import java.util.Scanner;

/**
 *
 * @author evygo
 */
public class Numeros {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int n = 0;
        int s = 0;
        String resp;
        do {
            System.out.println("Digite um número: ");
            n = teclado.nextInt();
            s += n;
            System.out.println("Quer continuar? [S/N]" );
            resp = teclado.next();
            
        } while (resp.equals("S"));
        System.out.println("A casa de todos os valores é " + s);
    }
}