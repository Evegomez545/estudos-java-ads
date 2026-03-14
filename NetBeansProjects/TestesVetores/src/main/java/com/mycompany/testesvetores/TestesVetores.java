/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testesvetores;

/**
 *
 * @author evygo
 */
public class TestesVetores {

    public static void main(String[] args) {
      
        int vet[] = { 1,2,3,4,5,6};
        
        for (int cc = 0; cc < vet.length; cc++) {
            if (vet[cc]%2 == 0) {
                System.out.println(vet[cc]+ " ");
                
            }
        }
               
    }
}
