package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Local: representa locales comerciales u oficinas; hereda de Inmueble.
*/
public class Local extends Inmueble {

    protected Tipo tipoLocal; // tipo del local: INTERNO o CALLE

    // Constructor que inicializa campos heredados y el tipo
    public Local(int id, int area, String dir, Tipo tipoLocal) {
        super(id, area, dir); // inicializa campos de Inmueble
        this.tipoLocal = tipoLocal; // asigna el tipo del local
    }

    // Imprime la información del local, incluye el tipo
    @Override
    public void imprimir() {
        super.imprimir(); // imprime datos básicos del inmueble
        System.out.println("Tipo de local: " + tipoLocal); // muestra si es INTERNO o CALLE
    }
}
