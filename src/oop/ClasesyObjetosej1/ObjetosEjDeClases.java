package oop.ClasesyObjetosej1;

/*
 * Una clase es un objeto, un contenedor de comportamientos, buscamos dar una especie de similitud con objetos reales tratando de 
 * simular un objeto tangible a traves del codigo
*/
//el nombre de la clase es la que representa al objeto
//a una clase para objeto no se le agrega main ya que eso va en la clase que servira para el punto de entrada de la aplicacion
public class ObjetosEjDeClases {

    public static void main(String[] args) {

        //EJEMPLO 1
        /*OBJETO 1 */
        //al llamar a una clase la instancia la podemos almacenar en una variable 
        var persona = new PersonEjDeClases("Neyser", 20); //ahora la clase ya es un objeto ya que fue instanciada, la podemos usar la clase Person es solo el envoltorio

        //persona.name = "Neyser";
        // ya con el constructor de clase creado y añadido valores(Ya no esta vacío) esto ya no funciona el querer dar valores al objeto de esta manera debe ser directamente al instanciar la clase ya que es lo que me obliga el constructor de clase
        //persona.age = 20;

        //llamada al metodo saludar
        persona.sayHelloo();
        persona.verificacionEdad();

        /*FIN OBJETO 1*/

        System.out.println("");
        /*OBJETO 2 */
        PersonEjDeClases persona2 = new PersonEjDeClases("Esmeralda", 24);
        persona2.sayHelloo();
        persona2.verificacionEdad();

        System.out.println("");
        /*OBJETO 3*/
        var persona3 = new PersonEjDeClases("Antonio", 34);
        persona3.sayHelloo();
        persona3.verificacionEdad();

        System.out.println("");
        /*OBJETO 4*/
        var persona4 = new PersonEjDeClases("Juan", 12);
        persona4.sayHelloo();
        persona4.verificacionEdad();

        System.out.println("");
        /*OBJETO 5*/
        var persona5 = new PersonEjDeClases("Adriana", 17);
        persona5.sayHelloo();
        persona5.verificacionEdad();


        /*EJEMPLO 2 Clase BOOK*/
        System.out.println("");
        var book = new Book("Hacía adelante", "Erwin Romel");
        book.MotrarDatos();
        
    }
}

