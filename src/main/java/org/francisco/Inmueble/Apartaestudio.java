package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Apartaestudio: tipo de apartamento (estudio) con 1 habitación.
*/
public class Apartaestudio extends Apartamento {
    private double valorArea; // valor por m² específico

    // Constructor que fuerza 1 habitación y 1 baño para apartaestudio
    public Apartaestudio(int id, int area, String dir) {
        super(id, area, dir, 1, 1); // apartaestudio tiene 1 habitación y 1 baño
        this.valorArea = 200; // valor por m² según la tabla
        calcularPrecioVenta(this.valorArea); // calcula precio usando valorArea
    }

    @Override
    public void imprimir() {
        System.out.println("=== Apartaestudio ===");
        super.imprimir(); // imprime datos heredados
    }
}
