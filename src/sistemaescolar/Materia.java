/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaescolar;


public class Materia {
    private String nombre;
    private String clave;
    private int horasSemanales;
    private int creditos;

    //Constructor por defecto
    public Materia() {}

    //Constructor con parámetros, para crear objetos
    public Materia(String nombre, String clave, int horasSemanales, int creditos) {
        this.nombre = nombre;
        this.clave = clave;
        this.horasSemanales = horasSemanales;
        this.creditos = creditos;
    }

    //Constructor de copia pq si
    public Materia(Materia otra) {
        this.nombre = otra.nombre;
        this.clave = otra.clave;
        this.horasSemanales = otra.horasSemanales;
        this.creditos = otra.creditos;
    }

    //Getters, ara que la tablita pueda leer los datos
    public String getNombre() { return nombre; }
    public String getClave() { return clave; }
    public int getCreditos() { return creditos; }
    public int getHorasSemanales() { return horasSemanales; }

    // Setters, Para guardar los cambios
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setClave(String clave) { this.clave = clave; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public void setHorasSemanales(int horas) { this.horasSemanales = horas; }
    
    
    /* * Con el override se sobreescribe el método toString para que los cmb 
    * muestren el NOMBRE de la materia en lugar de la dirección de memoria (igualito a como lo hacias con San vargas)
    */
    @Override
    public String toString() {
        // Aquí pon el nombre exacto de tu variable donde guardas el nombre de la materia
        return this.nombre; 
    }
}