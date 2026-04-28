/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglos;

import javax.swing.JOptionPane;

public class mimochila {
    public static void main(String[] args) {
        String[] mochila = new String[5];
        
        mochila[0]= "Computadora";
        mochila[1]= "Cartuchera";
        mochila[2]= "Cuaderno";
        mochila[3]= "Mouse";
        mochila[4]= "Cargador";
        
        JOptionPane.showMessageDialog(null, mochila[1]);
        JOptionPane.showMessageDialog(null, mochila[3]);
        
        for (int i= 0; i  < mochila.length; i ++) {
           JOptionPane.showMessageDialog(null, mochila[i]);

           
        
    }
    }
}