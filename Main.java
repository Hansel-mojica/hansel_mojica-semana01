import java.util.HashSet;
import java.util.Set;

public class Main {

    
    record Estudiante(String nombre, String cedula, double promedio) {}

    public static void main(String[] args) {

       
        Estudiante[] estudiantes = {
            new Estudiante("Samuel", "8-123-456", 71.5),
            new Estudiante("Ana", "8-987-654", 88.8),
            new Estudiante("Luis", "8-111-222", 32.9),
            new Estudiante("Maria", "8-333-444", 94.2)
        };

        
        System.out.println("Lista de estudiantes:");
        for (Estudiante e : estudiantes) {
            System.out.println(e.nombre() + " - Promedio: " + e.promedio());
        }

        
        Set<String> cedulas = new HashSet<>();

        for (Estudiante e : estudiantes) {
            cedulas.add(e.cedula());
        }

        
        cedulas.add("8-123-456");

        System.out.println("\nCedulas registradas:");
        System.out.println(cedulas);

        
        double suma = 0;

        for (Estudiante e : estudiantes) {
            suma += e.promedio();
        }

        double promedioGeneral = suma / estudiantes.length;

        System.out.println("\nPromedio general del grupo: " + promedioGeneral);
    }
}
