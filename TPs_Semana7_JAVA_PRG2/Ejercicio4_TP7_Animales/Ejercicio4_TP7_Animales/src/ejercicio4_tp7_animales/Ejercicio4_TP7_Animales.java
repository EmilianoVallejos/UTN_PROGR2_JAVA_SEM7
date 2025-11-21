/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio4_tp7_animales;

import java.util.ArrayList;
import java.util.List;
public class Ejercicio4_TP7_Animales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Ares"));
        animales.add(new Gato("Titon"));
        animales.add(new Vaca("Macarena"));
        animales.add(new Perro("Mechita"));
        animales.add(new Gato("Luna"));

        for (Animal animal : animales) {
            animal.describirAnimal();
            animal.hacerSonido();
            System.out.println();
        }
    }
    }
    

