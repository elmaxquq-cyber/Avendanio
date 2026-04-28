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
public class musicaGustar {
    public static void main(String[] args) {
        String[] musica = {"Bohemian Rhapsody", "Blinding Lights", "Billie Jean", "Thinking Out Loud",
        "They Call Me Sonic"};
        JOptionPane.showMessageDialog(null, musica[0]);
        JOptionPane.showMessageDialog(null, musica[4]);
        
        for (int i= 0; i  < musica.length; i ++) {
           JOptionPane.showMessageDialog(null, musica [i]);
        
        }
    }
}
