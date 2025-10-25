package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Oficina: representa oficinas; tienen atributo esGobierno y valor por m².
*/
public class Oficina extends Local { // hereda de Local
    private double valorArea; // valor por m² para oficinas
    private boolean esGobierno; // indica si la oficina es del gobierno

    // Constructor que inicializa atributos y calcula precio de venta
    public Oficina(int id, int area, String dir, Tipo tipoLocal, boolean esGobierno) {
        super(id, area, dir, tipoLocal); // constructor padre
        this.esGobierno = esGobierno; // asigna si es gubernamental
        this.valorArea = 450; // valor por m² según la tabla
        calcularPrecioVenta(this.valorArea); // calcula precio
    }

    @Override
    public void imprimir() {
        System.out.println("=== Oficina ==="); // encabezado
        super.imprimir(); // imprime datos heredados
        System.out.println("Es gubernamental: " + esGobierno); // muestra si es gov
    }
}
