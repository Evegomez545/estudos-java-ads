/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.resolucaosistema;
import java.awt.Toolkit;
import java.awt.Dimension;


/**
 *
 * @author evygo
 */
public class ResolucaoSistema {

    public static void main(String[] args) {
        Toolkit tk = Toolkit.getDefaultToolkit();
        Dimension d = tk.getScreenSize();
        System.out.println("A resolucao da sua tela e: " + d.width + " x " + d.height);
    }
}
