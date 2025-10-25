package org.francisco.Inmueble;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase CasaConjuntoCerrado: casa urbana en conjunto cerrado con administración y servicios.
*/
public class CasaConjuntoCerrado extends CasaUrbana {
    private double valorArea; // valor por m² para este tipo de casa
    private double valorAdministracion; // valor de administración mensual o valor asociado
    private boolean tienePiscina; // indica si incluye piscina
    private boolean tieneCamposDeportivos; // indica si incluye campos deportivos

    // Constructor que inicializa todos los atributos
    public CasaConjuntoCerrado(int id, int area, String dir, int hab, int banos, int pisos,
                               double valorAdministracion, boolean tienePiscina, boolean tieneCamposDeportivos) {
        super(id, area, dir, hab, banos, pisos); // constructor de CasaUrbana
        this.valorAdministracion = valorAdministracion; // asigna valor de administración
        this.tienePiscina = tienePiscina; // asigna si tiene piscina
        this.tieneCamposDeportivos = tieneCamposDeportivos; // asigna si tiene campos deportivos
        this.valorArea = 350; // valor por m² según la tabla
        calcularPrecioVenta(this.valorArea); // calcula el precio usando el valor por m²
    }

    // Imprime la información específica del conjunto cerrado
    @Override
    public void imprimir() {
        System.out.println("=== Casa Conjunto Cerrado ===");
        super.imprimir(); // imprime datos heredados
        System.out.println("Valor administración: $" + valorAdministracion); // muestra administración
        System.out.println("Piscina: " + tienePiscina); // muestra si tiene piscina
        System.out.println("Campos deportivos: " + tieneCamposDeportivos); // muestra campos deportivos
    }
}
