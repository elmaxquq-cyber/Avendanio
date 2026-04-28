/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglos;

import javax.swing.JOptionPane;

/**
 *
 * @author elmax
 */
public class comidaFavorita {
    public static void main(String[] args) {
        String[] comidasFavoritas  = new String[5];
        
        comidasFavoritas[0]= "Empanada de mondongo";
        comidasFavoritas[1]= "Caldo de cabeza de gallina";
        comidasFavoritas[2]= "Yema";
        comidasFavoritas[3]= "pixas";
        comidasFavoritas[4]= "mandarina";
        
        JOptionPane.showMessageDialog(null, comidasFavoritas[1]);
        for (int i= 0; i  < comidasFavoritas.length; i ++) {
           JOptionPane.showMessageDialog(null, comidasFavoritas [i]);
        
    }
  }
}