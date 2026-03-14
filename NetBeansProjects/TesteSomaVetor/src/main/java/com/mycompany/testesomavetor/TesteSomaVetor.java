/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testesomavetor;

import java.util.Arrays;

/**
 *
 * @author evygo
 */
public class TesteSomaVetor {

    public static void main(String[] args) {
        int vet[] = {10,20,30,40,50};
        int soma = 0;
        System.out.println(Arrays.toString(vet));
        
        for (int cc = 0; cc <vet.length; cc++) {
            soma += vet[cc];  
         
            
        } 
        
        System.out.println("A soma total é " + soma);
        
    }
    
}
