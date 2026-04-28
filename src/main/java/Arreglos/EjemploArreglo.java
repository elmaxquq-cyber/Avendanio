/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglos;
import javax.swing.JOptionPane;
public class EjemploArreglo {
    public static void main(String[] args) {
        String[] herramientas = {"Espada", "Pico", "Hacha"};
        
        
        for (int i= 0; i  < herramientas.length; i ++) {
           JOptionPane.showMessageDialog(null, herramientas[i]);
        }
    }
}
