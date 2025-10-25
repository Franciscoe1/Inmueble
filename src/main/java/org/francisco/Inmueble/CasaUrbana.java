package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase CasaUrbana: representa casas urbanas; sirve como base para tipos urbanos.
*/
public class CasaUrbana extends Casa {
    // Constructor redundante que llama al constructor padre; se deja por claridad UML
    public CasaUrbana(int id, int area, String dir, int hab, int banos, int pisos) {
        super(id, area, dir, hab, banos, pisos); // llama al constructor de Casa
    }
}
