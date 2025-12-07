package oop.modificadores;

public class Student {

    private        int id;
    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;

    //Constructor
    public Student(int id, String nombre, double nota1, double nota2, double nota3) {
        this.id = id;
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    //getter y setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    
    /*
    MTDOS Perzonalizados
    */

    //mostrar información
    public void displeyInfo(){
        // Cartel de información
        //System.out.println("___________________________________________________________________________________________________________________");
        //System.out.printf("| %-12s | %-20s | %-22s | %-22s | %-22s |\n", "Nro de lista", "Nombre", "Actividad 1 formativa", "Actividad 2 formativa", "Actividad 3 formativa");
        //System.out.println("___________________________________________________________________________________________________________________");

        // Datos de la operación
        System.out.printf("| %-12s | %-20s | %-22s | %-22s | %-22s |\n", id, nombre, nota1, nota2, nota3);
        System.out.println("___________________________________________________________________________________________________________________");

    }
    
    //Calcular promedio
    //TODO: crear esta funcinalidad ya que de momento esta limitado a o que pide el ejercicio
    public double PromedioGrupal(double totalAlumnos, int acumulador)
    {
        return acumulador / totalAlumnos;
    }
    
    //mostrar promedio
    public void mostrarPromedio(double acumulador, int totalAlumnos)
    {
        System.out.println("Promedio grupal: "+ PromedioGrupal(acumulador, totalAlumnos));
    }
}
