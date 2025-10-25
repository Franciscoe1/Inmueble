package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase InmuebleVivienda: extiende Inmueble e incluye atributos comunes a viviendas.
*/
public class InmuebleVivienda extends Inmueble {
    protected int numeroHabitaciones; // número de habitaciones
    protected int numeroBanos; // número de baños

    // Constructor que inicializa los campos de Inmueble y los propios de vivienda
    public InmuebleVivienda(int id, int area, String dir, int hab, int banos) {
        super(id, area, dir); // llama al constructor de la clase padre Inmueble
        this.numeroHabitaciones = hab; // asigna número de habitaciones
        this.numeroBanos = banos; // asigna número de baños
    }

    // Sobrescribe el método imprimir para incluir los datos de la vivienda
    @Override
    public void imprimir() {
        super.imprimir(); // imprime los datos de Inmueble
        System.out.println("Número de habitaciones: " + numeroHabitaciones); // muestra habitaciones
        System.out.println("Número de baños: " + numeroBanos); // muestra baños
    }
}
