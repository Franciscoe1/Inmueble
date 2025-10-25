package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase ApartamentoFamiliar: apartamento que paga administración y tiene valor propio por m².
*/
public class ApartamentoFamiliar extends Apartamento {
    private double valorArea; // valor por m² para apartamento familiar
    private double valorAdministracion; // valor de administración mensual

    // Constructor que inicializa los atributos y calcula precio
    public ApartamentoFamiliar(int id, int area, String dir, int hab, int banos, double valorAdministracion) {
        super(id, area, dir, hab, banos); // constructor padre
        this.valorAdministracion = valorAdministracion; // asigna administración
        this.valorArea = 300; // valor por m² según la tabla
        calcularPrecioVenta(this.valorArea); // calcula precio de venta
    }

    @Override
    public void imprimir() {
        System.out.println("=== Apartamento Familiar ===");
        super.imprimir(); // imprime datos heredados
        System.out.println("Valor administración: $" + valorAdministracion); // muestra administración
    }
}
