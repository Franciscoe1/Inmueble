package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Casa: representa viviendas de tipo casa, extiende InmuebleVivienda.
*/
public class Casa extends InmuebleVivienda {
    protected int numeroPisos; // número de pisos de la casa

    // Constructor: inicializa campos heredados y número de pisos
    public Casa(int id, int area, String dir, int hab, int banos, int pisos) {
        super(id, area, dir, hab, banos); // constructor de la clase padre
        this.numeroPisos = pisos; // asigna el número de pisos
    }

    // Imprime información de la casa, incluyendo número de pisos
    @Override
    public void imprimir() {
        super.imprimir(); // imprime información de InmuebleVivienda
        System.out.println("Número de pisos: " + numeroPisos); // muestra los pisos
    }
}
