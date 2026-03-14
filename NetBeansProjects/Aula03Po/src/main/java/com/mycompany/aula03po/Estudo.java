/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula03po;


public class Estudo {
    
    String materia;
    float tempo;
    boolean focado;
    
    void status(){
        
        System.out.println("Materia: " + this.materia);
        System.out.println("Tempo: " + this.tempo);
        System.out.println("Focado: " + this.focado);
        
             
        
    }
    
    void aprender () {
        if(this.focado == true){
            System.out.println("Sucesso! Voce esta aprendendo " + this.materia);
            
        }else{
            System.out.println("ERRO! Você precisa largar o celular para aprender");
        }
        
       
    }
 
    
    
}
