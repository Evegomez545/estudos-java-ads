/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estruturaderepeticao;

/**
 *
 * @author evygo
 */
public class EstruturaDeRepeticao {

    public static void main(String[] args) {
      
      int cc = 0;
      while (cc<10) {
          cc++;
          if( cc == 2|| cc == 3 || cc == 4){
              continue;
          }
          if (cc == 7) {
              break;
          }
          System.out.println("cambalhota " + (cc+1));
          
      }
        
    }
}
