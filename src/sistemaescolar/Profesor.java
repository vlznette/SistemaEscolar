/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaescolar;

public class Profesor {
    private String nombre;
    private int numNomina;
    private double sueldoHora;
    private Materia materiaImpartida; //Solo una materia o puede ser null

    //Constructor vacio otra vez
    public Profesor() {}

    //Constructor con parametros para crear los objetos
    public Profesor(String nombre, int numNomina, double sueldoHora, Materia materia) {
        this.nombre = nombre;
        this.numNomina = numNomina;
        this.sueldoHora = sueldoHora;
        this.materiaImpartida = materia;
    }

    //Otro constructor de la copy
    public Profesor(Profesor otro) {
        this.nombre = otro.nombre;
        this.numNomina = otro.numNomina;
        this.sueldoHora = otro.sueldoHora;
        this.materiaImpartida = otro.materiaImpartida;
    }

    // Metodo para calcular el sueldo semanal
    public double calcularSueldoSemanal() {
        if (materiaImpartida == null) {
            return 0.0;
        } else {
            return sueldoHora * materiaImpartida.getHorasSemanales();
    }
}

    // Getters y Setters pq si
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getNumNomina() { return numNomina; }
    public void setNumNomina(int numNomina) { this.numNomina = numNomina; }
    public double getSueldoHora() { return sueldoHora; }
    public void setSueldoHora(double sueldoHora) { this.sueldoHora = sueldoHora; }
    public Materia getMateriaImpartida() { return materiaImpartida; }
    public void setMateriaImpartida(Materia materia) { this.materiaImpartida = materia; }
}