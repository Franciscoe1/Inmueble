package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase LocalComercial: local que está en un centro comercial, tiene valor por m² propio.
*/
public class LocalComercial extends Local {
    private double valorArea; // valor por m² para locales comerciales
    private String centroComercial; // nombre del centro comercial donde está ubicado

    // Constructor que inicializa todos los campos y calcula el precio
    public LocalComercial(int id, int area, String dir, Tipo tipoLocal, String centroComercial) {
        super(id, area, dir, tipoLocal); // constructor de Local
        this.centroComercial = centroComercial; // asigna centro comercial
        this.valorArea = 400; // valor por m² según la tabla
        calcularPrecioVenta(this.valorArea); // calcula el precio de venta
    }

    @Override
    public void imprimir() {
        System.out.println("=== Local Comercial ==="); // encabezado
        super.imprimir(); // imprime datos heredados
        System.out.println("Centro comercial: " + centroComercial); // muestra el centro comercial
    }
}
