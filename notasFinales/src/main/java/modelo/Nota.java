/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author camilocardonasuarez
 */
public class Nota {
    private double [] notas;

    public Nota(double[] notas) {
        this.notas = notas;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }
    


    public int contarSuperiores(){
        
        int contador=0;
        
        for (int i=0; i<notas.length; i++){
            if (notas[i]>=3){
                contador++;
            }
        }
        return contador;
    }
    public void mostrar() {
        System.out.println("Cantidad de notas mayores o iguales a 3.0: " + contarSuperiores());
    }
    
}
