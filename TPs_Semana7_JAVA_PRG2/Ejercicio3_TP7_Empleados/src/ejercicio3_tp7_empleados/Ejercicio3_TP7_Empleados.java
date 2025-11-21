/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2_tp7_empleados;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emili
 */
public class Ejercicio2_TP7_Empleados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Ana", 800000));
        empleados.add(new EmpleadoTemporal("Luis", 1000, 300));
        empleados.add(new EmpleadoPlanta("Carlos", 900000));
        empleados.add(new EmpleadoTemporal("Maria", 1200, 300));

        for (Empleado emp : empleados) {
            System.out.println("Nombre: " + emp.nombre + " - Sueldo: $" + emp.calcularSueldo());
            
            if (emp instanceof EmpleadoPlanta) {
                System.out.println("Tipo: Empleado de Planta");
            } else if (emp instanceof EmpleadoTemporal) {
                System.out.println("Tipo: Empleado Temporal");
            }
            System.out.println("----------------------");
        }
    
    }
    
}
