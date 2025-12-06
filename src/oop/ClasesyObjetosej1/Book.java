package oop.ClasesyObjetosej1;

public class Book {

    //atributo
    String titulo;
    String autor;

    //constructor
    public Book(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }

    //metodos
    public void MotrarDatos(){
        System.out.println("Titulo: " + titulo + "\nAutor: "+autor);
    }

}
