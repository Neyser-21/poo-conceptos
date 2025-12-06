package oop.ClasesyObjetosej1;

//Crea una clase Dog con un método bark() que imprima su sonido.
public class Dog {
    String sonido;
    
    //constructor
    public Dog(String sonido) {
        this.sonido = sonido;
    }

    //getter
    public String getSonido() {
        return sonido;
    }

    //setter
    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    //metodo bark para imprimir su sonido
    public void bark(){
        System.out.println(sonido);
    }

    public static void main(String[] args) {
        var perro = new Dog("Guau");
        perro.bark();

        perro.setSonido("Woff");
        System.out.println("Doggy hace: " + perro.getSonido());
        //perro.bark();
    }
    
}
