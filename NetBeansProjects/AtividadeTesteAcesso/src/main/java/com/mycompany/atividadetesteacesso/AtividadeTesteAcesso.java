/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadetesteacesso;

import java.util.Scanner;

/**
 *
 * @author evygo
 */
public class AtividadeTesteAcesso {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("--- SISTEMA UNIMED ---");
        System.out.print("Digite a senha: ");
        
        String senha = teclado.nextLine();
        if (senha.equals ("Unimed123")) {
            System.out.print("Acesso Permitido");
        } else {
            System.out.println("Senha Incorreta. Tente novamente");
        }
    }
}
