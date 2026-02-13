/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaescolar;

public class Alumno {
    private String matricula;
    private String nombre;
    private int edad;
    private Curso cursoInscrito; //Solo puede tener un curso

    public Alumno() {}

    public Alumno(String matricula, String nombre, int edad, Curso curso) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.edad = edad;
        this.cursoInscrito = curso;
    }

    public Alumno(Alumno otro) {
        this.matricula = otro.matricula;
        this.nombre = otro.nombre;
        this.edad = otro.edad;
        this.cursoInscrito = otro.cursoInscrito;
    }

    public Curso getCurso() {
    return this.cursoInscrito; // O como se llame tu variable de tipo Curso
}

    public String getMatricula() { return matricula; }
    public void setMatricula(String mat) { this.matricula = mat; }
    public String getNombre() { return nombre; }
    public void setNombre(String nom) { this.nombre = nom; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public Curso getCursoInscrito() { return cursoInscrito; }
    public void setCursoInscrito(Curso curso) { this.cursoInscrito = curso; }
}