package sistemaescolar;
import java.util.ArrayList;

public class DatosGlobales {
    /* Se crearon las listas estaticas para que sean las mismas en todo el programa
 *  así cuando se cierre una ventana no se va a perder la info
 */
    public static ArrayList<Materia> listaMaterias = new ArrayList<>();
    public static ArrayList<Profesor> listaProfesores = new ArrayList<>();
    public static ArrayList<Curso> listaCursos = new ArrayList<>();
    public static ArrayList<Alumno> listaAlumnos = new ArrayList<>();
}