/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Matriz;

/**
 *
 * @author elmax
 */
public class Arena {
    public static void main(String[] args) {
        String[][] cartas = new String[3][3];
        
        cartas [1][1] = "Sapo de fuego";
        cartas [2][2] = "choza de yupis";
        cartas [1][2] = "panda";
        
        for (int i = 0; i < cartas.length; i++) {
            
            for (int j = 0; j < cartas.length; j++) {
               System.out.println("["+cartas[i][j]+"]"); 
                
            }
            
            System.out.println();
        }

       
    }
}
