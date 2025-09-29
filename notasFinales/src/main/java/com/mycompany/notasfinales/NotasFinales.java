/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.notasfinales;
import java.util.Scanner;
import modelo.Nota;
/**
 *
 * @author camilocardonasuarez
 */
public class NotasFinales {

    public static void main(String[] args) {
        
        Scanner teclado= new Scanner(System.in);
        double[] notas = new double [5];
        
        for (int i =0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " +(i+1) + ": ");
            notas[i] = teclado.nextDouble();
        }
        
        Nota misNotas = new Nota(notas);
        misNotas.mostrar();
    }
}
