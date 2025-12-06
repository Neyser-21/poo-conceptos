package oop.ClasesyObjetosej1;
//todo lo que se puede instanciar es un objeto, menos los datos primitivos
//creando una clase persona o un bjeto persona
public class PersonEjDeClases {

    //la clase puede almacenar atributos que son las caracteristicas del objeto y tambien comportamientos (funciones o metodos)
    /*EJ*///atributos
    
    String name;
    int age;

    //constructor de clase(Es el mecanizmo de inicialización) permite inicializar el objeto con valores desde el moment de su creacion obligando a que si quiero instanciar una clase, esta debe tener estos valores
     
    public PersonEjDeClases(String name, int age) {
        /* name = name; al instanciar los atributos asi no funciona ya que no estamos establecioendo valoes a los atributos a nivel de clase sino que es como decir este es lo mismo que este(String name = name), eso lo solucionamos agregando la palabra reservada this, con esto se hace referencia a los valores en el contexto de clase (los atributos globales)
        age = age; */
        
        this.name = name;
        this.age = age;

        //en el constructor podemoshacer mas cosas como por ejemplo
        //this.name = "Nombre: " + name;
       
        //this es como decir dentro de la clase q hay y podemos ver sus atributos, asi podemos diferenciar entre los parametros de clase global y cuales son los parametros que yo utilizo en el constructor de clase aunq tengan el mismo nombre, asi nos aseguramos de hacer referencia a esas propiedades que estan dentro de la clase y no lo que estamos pasando por parametro y que tiene un scope mas local, que hace referencia solo a lo que tenemos entre parentesis
    }

    /*Esto se puede hacer de este modo ya que los nombres no son iguales no se estaria dando valores a si mismo, sin embargo esto es considerado una mala practica ya que se trata de mantener el mismo nombre en la medida de lo posible
    */
    //public Person(String namee, int agee){
    //    name = namee;
    //    age = agee;
    //}

    //comportamiento o métodos (saludar)
    public void sayHelloo() {
        System.out.println("Hola, soy "+name + " y tengo "+ age + " años.");
    }

    public void verificacionEdad(){
        if(age > 18) {
            System.out.println(name +" Ya podrias solicitar el carnet de conducir");
        }
        else{
            System.out.println(name +" Aún no tienes la edad suficiente para solicitar el carnet de conducir");
        }
    }

}

//que es en realidad un objeto?
//cuando la clase se acaba convirtiendo en un objeto, un objeto es una instancia de una clase; algo real que podemos manipular persona era el envoltorio con  sus atributos y comportamientos pero para poder usar a persona debemos hacer un new person que lo instanciamos, podemos almacenar en una variable para empezar a trabajar con el 


/*Conclusión
 * Las clases van a definir como sera el objeto, los objetos directamente son las instancias, por esa razon podemos crear mas muchos objetos de la misma clase 
 * 
*/