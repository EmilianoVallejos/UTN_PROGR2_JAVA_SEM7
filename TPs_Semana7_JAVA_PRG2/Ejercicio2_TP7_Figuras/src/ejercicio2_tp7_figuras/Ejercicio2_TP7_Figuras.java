/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2_tp7_figuras;

/**
 *
 * @author emili
 */
public class Ejercicio2_TP7_Figuras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            Figura[] figuras = {
                new Circulo(5),
                new Rectangulo(4, 6),
                new Circulo(3),
                new Rectangulo(2, 8)
        };
        for (Figura figura : figuras) {
            figura.mostrarArea();
        }
    }
    }
    
}
