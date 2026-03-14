/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vetoresencontrarvalor;

import java.util.Arrays;

/**
 *
 * @author evygo
 */
public class VetoresEncontrarValor {

    public static void main(String[] args) {
        int vet [] = { 3,4,7,8,9,10,6};
        int p = Arrays.binarySearch(vet,3,4,2) ;  
        System.out.println("A posicao encontrada foi:" + p);
    }
}
