/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula04po;

public class Treinar {
    
    String quadriceps;
    float tempo;
    boolean disciplinada;
    
    void status()  {
        System.out.println("Treinando: " + this.quadriceps);
        System.out.println("Tempo na academia: " + this.tempo);
        System.out.println("Disciplinada: " + this.disciplinada);
                
    }
    void disciplinada() {
        if(this.disciplinada == true){
            System.out.println("Parabens pelo foco!!");
        } else {
            System.out.println("Precisa focar mais");
        }
    }
    
    
}
