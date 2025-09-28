/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopractico5.Ejercicio7;

/**
 *
 * @author Agustin
 */
public class Conductor {
    private String nombre;
    private String licencica;
    private Vehiculo vehiculo;

    public Conductor(String nombre, String licencica) {
        this.nombre = nombre;
        this.licencica = licencica;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        if(vehiculo != null && vehiculo.getConductor() != this){
            vehiculo.setConductor(this);
        }
    }
}
