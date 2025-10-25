package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Apartamento: representa departamentos; hereda de InmuebleVivienda.
*/
public class Apartamento extends InmuebleVivienda {
    // Constructor simple que delega al padre
    public Apartamento(int id, int area, String dir, int hab, int banos) {
        super(id, area, dir, hab, banos); // llama al constructor de InmuebleVivienda
    }
}
