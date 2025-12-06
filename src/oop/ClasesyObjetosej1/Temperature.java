package oop.ClasesyObjetosej1;


    // 5. Crea una clase Temperature con el atributo privado celsius. El método setCelsius(double celsius) solo debe aceptar valores entre -100 y 100.
public class Temperature {
    private double celsius;


    //contructor
     public Temperature(double celsius) {
        this.celsius = celsius;
    }

    //stter y getter
    public double getCelsius() {
        return celsius;
        
    }

    public void setCelsius(double celsius) {

        if(celsius < -100 || celsius > 100){
            System.out.println("Ingrese un valor valido");
        }
        else{

            this.celsius = celsius;
        }
    }

    public void mostrarTemperatura(){
        //System.out.println("Temperatura : "+ celsius);
        if(celsius > -100 || celsius < 100){
            //System.out.println("Ingrese un valor valido");
             System.out.println(celsius);
        }
        else{
            System.out.println("Ingrese un dato válido");
        }
        
    }


    public static void main(String[] args) {
         
        var temperatura = new Temperature(20);
        temperatura.setCelsius(200);
        temperatura.mostrarTemperatura();
    }

}
 