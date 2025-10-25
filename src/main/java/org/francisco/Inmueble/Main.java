package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Main: punto de entrada del programa con ejemplos de uso.
*/
public class Main {
    public static void main(String[] args) {
        // Creamos una casa en conjunto cerrado con ejemplos de valores
        CasaConjuntoCerrado casa = new CasaConjuntoCerrado(
            101, // identificador
            120, // area en m²
            "Av. Central 123", // dirección
            4, // número de habitaciones
            3, // número de baños
            2, // número de pisos
            250.0, // valor administración
            true, // tiene piscina
            true  // tiene campos deportivos
        );
        casa.imprimir(); // imprimimos la información de la casa

        System.out.println("\n--------------------------\n");

        // Creamos un apartaestudio (1 hab, 1 baño) de ejemplo
        Apartaestudio estudio = new Apartaestudio(202, 45, "Calle 10 #12-30");
        estudio.imprimir(); // imprimimos la info del apartaestudio

        System.out.println("\n--------------------------\n");

        // Creamos una oficina que da a la calle y es gubernamental
        Oficina oficina = new Oficina(303, 60, "Cra. 45 #8-12", Tipo.CALLE, true);
        oficina.imprimir(); // imprimimos la info de la oficina

        System.out.println("\n--------------------------\n");

        // Creamos un local comercial ubicado en un centro comercial
        LocalComercial local = new LocalComercial(404, 100, "Local 12 - Plaza Norte", Tipo.INTERNO, "Plaza Norte");
        local.imprimir(); // imprimimos la info del local comercial
    }
}
