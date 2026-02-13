/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaescolar;

public class Curso {
    private String nombre;
    private Materia[] materias = new Materia[3]; // Siempre deben ser tres materias, no mas... y no menos, por eso el precioso arreglo

    public Curso() {}

    public Curso(String nombre, Materia m1, Materia m2, Materia m3) {
        this.nombre = nombre;
        this.materias[0] = m1; //Asignarle un campito a cada objeto materia
        this.materias[1] = m2;
        this.materias[2] = m3;
        
    }

    public Curso(Curso otro) {
        this.nombre = otro.nombre;
        this.materias = otro.materias.clone();
    }

    // Metodo oara sumar los creditos del curso
    public int getCreditosTotales() {
        int suma = 0;
        for (Materia m : materias) {
            if (m != null) suma += m.getCreditos();
        }
        return suma;
    }
    

    // Getters y Setters again
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Materia[] getMaterias() { return materias; }
    
    /* * Con el override se sobreescribe el método toString para que los cmb 
    * muestren el NOMBRE de la materia en lugar de la dirección de memoria (igualito a como lo hacias con San vargas)
    */
    @Override 
    public String toString() { return nombre; }
}