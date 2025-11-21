/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2_tp7_empleados;

public class EmpleadoPlanta extends Empleado {

    private final double sueldoBase;

    public EmpleadoPlanta(String nombre, double sueldoBase) {
        super(nombre); // ahora sí funciona correctamente porque hereda de Empleado
        this.sueldoBase = sueldoBase;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase;
    }
}

