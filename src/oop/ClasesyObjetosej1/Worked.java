package oop.ClasesyObjetosej1;

//Crea una clase Worker que reciba nombre y salario, y un método para mostrar su salario.


public class Worked {

    private String name;
    private double salario;

    public Worked(String name, double salario) {
        this.name = name;
        this.salario = salario;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    //mostrar nombre y salario
    public void MostrarNombreSalario(){
        System.out.println("Nombre: "+ name );
        System.out.println("Salario: "+ salario);
    }

    //metodo main principal
    public static void main(String[] args) {

        //objeto y metodo q muestra el salario
        Worked empleado = new Worked("Neyser", 560);
        empleado.setSalario(1200);

        empleado.MostrarNombreSalario();

        double descontar = 0;
        double impuestoMayor = 0.15;
        double impuestoMenor = 0.10;
        double totalARecibir = 0;

        //aplicacion de impuesto de acuerdo a su salario
        if(empleado.getSalario() > 1000){
            System.out.println("\nUd debe pagar un 15% de impuesto ");
            descontar = empleado.getSalario() * impuestoMayor;
        }
        else{
            System.out.println("\nud debe pagar 10% de impuestos");
            descontar = empleado.getSalario() * impuestoMenor;
        }

        //restar el impuesto al salario 
        totalARecibir = empleado.getSalario() - descontar;

        //mostar resultados
        System.out.println("Total a descontar: "+ descontar);
        System.out.println("Total a recibir: "+ totalARecibir);
    }

}
