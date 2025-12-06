package oop.ClasesyObjetosej1;

public class CarTwo {

    private String brand;
    private String model;
    private double speed;

    //constructor
    public CarTwo(String brand, String model, double speed ){
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }


    public String getBrand() {
        return brand;
    }


    public void setBrand(String brand) {
        this.brand = brand;
    }


    public String getModel() {
        return model;
    }


    public void setModel(String model) {
        this.model = model;
    }


    public double getSpeed() {
        return speed;
    }


    public void setSpeed(double speed) {

        if(speed < 0 )
        this.speed = speed;
    }

    //metodo
    public void displeyInfo(){
        System.out.println("Marca: "+ brand);
        System.out.println("Modelo: "+ model);
        System.out.println("Velocidad máxima: "+ speed+ " Km/h");
    }

    public static void main(String[] args) {

        CarTwo car = new CarTwo("Nissan", "GTR-Spear", 0);
        car.setSpeed(200);

        car.displeyInfo();
        
        if(car.speed <= 0 ) {
            System.out.println("La velocidad máxima del vehiculo no puede ser menor a cero");
        }
        else {
            car.displeyInfo();
        }
    }

}
