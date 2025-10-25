package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase CasaRural: hereda de Casa y añade atributos propios de casas rurales.
*/
public class CasaRural extends Casa {
    private double valorArea; // valor por metro cuadrado específico para casa rural
    private int distanciaCabecera; // distancia a la cabecera (km)
    private int altitud; // altitud sobre el nivel del mar (m)

    // Constructor que inicializa todos los campos incluyendo los de la clase padre
    public CasaRural(int id, int area, String dir, int hab, int banos, int pisos,
                     int distanciaCabecera, int altitud) {
        super(id, area, dir, hab, banos, pisos); // llama al constructor de Casa
        this.distanciaCabecera = distanciaCabecera; // asigna distancia
        this.altitud = altitud; // asigna altitud
        this.valorArea = 200; // establece el valor por m² para casa rural según la tabla
        calcularPrecioVenta(this.valorArea); // calcula el precio de venta usando valorArea
    }

    // Imprime los datos específicos de CasaRural además de los heredados
    @Override
    public void imprimir() {
        System.out.println("=== Casa Rural ===");
        super.imprimir(); // imprime info heredada
        System.out.println("Distancia a cabecera: " + distanciaCabecera + " km"); // distancia
        System.out.println("Altitud: " + altitud + " m"); // altitud
    }
}
