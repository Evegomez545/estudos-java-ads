/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testevetormaiormenor;

import java.util.Arrays;

/**
 *
 * @author evygo
 */
public class TesteVetorMaiorMenor {

    public static void main(String[] args) {
        
        int vet[] = { 5,8,6,9,10};
        int maior = vet[0];
        int menor = vet[0];
        System.out.println(Arrays.toString(vet));
        
        for(int cc=0; cc<vet.length;cc++){
            if(vet[cc] > maior){
                maior = vet[cc];
            }
            if (vet[cc] < menor) {
                menor = vet[cc];
                
            }
        }
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        
        
                
                
    }
}
