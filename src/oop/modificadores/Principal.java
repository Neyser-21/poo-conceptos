package oop.modificadores;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //variables de datos de estudiante
        int id = 0;
        String nombre = "";
        double nota1 = 0;
        double nota2 = 0;
        double nota3 = 0;

        double acumulador = 0;
        int totalAlumnos = 0;
        List<Student> listaEstudiantes = new ArrayList<Student>();
        
        Student student = new Student(id, nombre, nota1, nota2, nota3);

        //llamada al metodo de la lectura de datos
        lecturaDatos(id, nombre, nota1, nota2, nota3, sc, listaEstudiantes, acumulador, totalAlumnos, student);

        //mostrar Informacion guardada
        System.out.println("\nInformacion del estudiante\n");
        // Cartel de información
        System.out.println("___________________________________________________________________________________________________________________");
        System.out.printf("| %-12s | %-20s | %-22s | %-22s | %-22s |\n", "Nro de lista", "Nombre", "Actividad 1 formativa", "Actividad 2 formativa", "Activid 3 formativa");
        System.out.println("___________________________________________________________________________________________________________________");

        for (Student i : listaEstudiantes) {
            i.displeyInfo();
            System.out.println(" ");
        }

        student.mostrarPromedio(acumulador, totalAlumnos);

        sc.close();
    }

    
    //Metodo de lectura de datos
    public static void lecturaDatos(int id, String nombre,double nota1, double nota2, double nota3, Scanner sc, List<Student> listaEstudiantes, double acumulador, int totalAlumnos, Student student){

        String continuar = "s";
        
        do {
                try {

                    id++;
                    System.out.println("Escriba el nombre del alumno: "+ id);
                    nombre = sc.nextLine();

                    System.out.println("Escriba la nota 1 del Alumno: ");
                    nota1 = sc.nextDouble();
                    
                    System.out.println("Nota 2: ");
                    nota2 = sc.nextDouble();

                    System.out.println("Nota 3: ");
                    nota3 = sc.nextDouble();

                    acumulador = nota1 + nota2 + nota3;
                    acumulador += acumulador;

                    //crear objeto y añadir a la lista 
                    //Student student = new Student(id, nombre, nota1, nota2, nota3);
                    listaEstudiantes.add(student);


                    //limpiar el buffer ya que el dato anterior es un número
                    sc.nextLine();
                    
                    //contar la cantidad de alumnos registrados
                    totalAlumnos++;

                    System.out.println("Desea añadir otro estudiante? \"s\" \"n\" ");
                    continuar = sc.nextLine();
                } 

                catch (Exception e) 
                {
                    System.out.println("Dato invalido intente de nuevo");
                    sc.nextLine();
                    continuar = "s";
                    totalAlumnos--;
                    id--;
                }    
                
        } while (continuar.equals("s"));
        
    }

}
