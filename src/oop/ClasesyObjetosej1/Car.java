package oop.ClasesyObjetosej1;

//Crea una clase Car con atributos brand y model y un método showData().
public class Car {

    private String brand;
    private String model;

    //constructor recordar que no lleva ni void pero si el mismo nombre de clase
    public Car(String brand, String model){
        this.brand = brand;
        this.model = model;
    }

    //getter brand
    public String getBrand(){
        return brand;
    }

    //setter brand
    public void setBrand(String brand){
        if (brand == null || brand.trim().isEmpty()) {
        System.out.println("La marca no puede estar vacía.");
        return;
        }
        this.brand = brand;
    }

    //getter model
    public String getModel(){
        return model;
    }

    //setter model
    public void setModel(String model){
        this.model = model;
    }

    //metodo para mostrar informacion
    public void showData(){
        System.out.println("Vehículo");
        System.out.println("Marca: " + brand);
        System.out.println("Modelo: "+ model);
    }

    public static void main(String[] args) {
        Car carro = new Car("Mitsubishi", "AV-g16");
        carro.showData();

        carro.setBrand("Nissan");
        carro.setModel("GTR-V1");

        System.out.println("\nAuto: " + carro.getBrand());
        System.out.println("Modelo: "+ carro.getModel());

    }
}
