package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase base Inmueble con atributos comunes a todos los inmuebles.
*/
public class Inmueble {
    protected int identificadorInmobiliario; // identificador único del inmueble (entero)
    protected int area; // área en metros cuadrados (entero)
    protected String direccion; // dirección como cadena de texto
    protected double precioVenta; // precio calculado de venta (double)

    // Constructor: inicializa identificador, área y dirección
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario; // asigna el id
        this.area = area; // asigna el área
        this.direccion = direccion; // asigna la dirección
        this.precioVenta = 0.0; // inicializa el precio en 0.0
    }

    // Método para calcular el precio de venta según un valor por metro cuadrado dado
    public double calcularPrecioVenta(double valorArea) {
        this.precioVenta = this.area * valorArea; // multiplica área por valor por m²
        return this.precioVenta; // devuelve el precio calculado
    }

    // Método para imprimir los datos básicos del inmueble
    public void imprimir() {
        System.out.println("Identificador Inmobiliario: " + identificadorInmobiliario); // muestra id
        System.out.println("Área: " + area + " m²"); // muestra área
        System.out.println("Dirección: " + direccion); // muestra dirección
        System.out.println("Precio de Venta: $" + precioVenta); // muestra precio
    }
}
