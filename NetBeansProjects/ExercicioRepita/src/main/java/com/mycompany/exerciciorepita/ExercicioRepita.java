/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exerciciorepita;
import javax.swing.JOptionPane;
/**
 *
 * @author evygo
 */
public class ExercicioRepita {

    public static void main(String[] args) {
        
        int n, s = 0;
        do {
            n = Integer.parseInt(JOptionPane.showInputDialog(null, 
                    "Informe um número: valor 0 interrompe"));
            
            s += n;
        } while (n != 0);
        JOptionPane.showMessageDialog(null, "<html>Resultado final --> " + "<br>Somatorio vale " + s + "</html>");
        
        
    }
}
