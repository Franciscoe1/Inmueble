package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase CasaIndependiente: casa urbana independiente con valor por m² propio.
*/
public class CasaIndependiente extends CasaUrbana {
    private double valorArea; // valor por m² para casas independientes

    // Constructor donde se establece el valor por m² y se calcula el precio
    public CasaIndependiente(int id, int area, String dir, int hab, int banos, int pisos) {
        super(id, area, dir, hab, banos, pisos); // constructor padre
        this.valorArea = 400; // según la tabla
        calcularPrecioVenta(this.valorArea); // calcula el precio de venta
    }

    @Override
    public void imprimir() {
        System.out.println("=== Casa Independiente ===");
        super.imprimir(); // imprime datos heredados
    }
}
