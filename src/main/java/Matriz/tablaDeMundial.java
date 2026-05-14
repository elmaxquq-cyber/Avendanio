/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Matriz;

/**
 *
 * @author elmax
 */
public class tablaDeMundial {
    public static void main(String[] args) {
        String [][] tablero = new String[8][2];
        
        
        
        tablero [0][0] = "Argentina";
        tablero [0][1] = "        2";
        
        tablero [1][0] = "Brasil";
        tablero [1][1] = "         1";
        
        tablero [2][0] = "Espania";
        tablero [2][1] = "         3";
        
        tablero [3][0] = "Mexico";
        tablero [3][1] = "         0";
        
        tablero [4][0] = "Francia";
        tablero [4][1] = "         4";
        
        tablero [5][0] = "Alemania";
        tablero [5][1] = "2";
        
        tablero [6][0] = "Japon";
        tablero [6][1] = "1";
        
        tablero [7][0] = "Portugal";
        tablero [7][1] = "5";
        
        System.out.println("Seleccion    Goles");
        

        
        
        
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print("["+tablero[i][j]+"]");
            }
            System.out.println();
            
        }
          
    }
   
}
