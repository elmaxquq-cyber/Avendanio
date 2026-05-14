/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Matriz;

/**
 *
 * @author elmax
 */
public class demoMatrizz {
    public static void main(String[] args) {
        
    String[][] arena = new String[5][5];
    
    //colocamos un barbaro en la fila 1 columna 3
    arena [1][3] = "barbaro";
    arena [2][1] = "pandilla de duendes";
    arena [4][4] = "caballero";
    arena [3][2] = "arqueras";
    arena [4][4] = "pincesa";
    
  
        
        //filas
        for (int i = 0; i < arena.length; i++) {
            //columnas
            for (int j = 0; j < arena.length; j++) {
                System.out.println("["+arena[i][j]+"]");
                
                
            }
            System.out.println();
            
        }
    } 
}
