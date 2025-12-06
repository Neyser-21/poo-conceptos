package oop.ClasesyObjetosej1;

// Crea una clase Product y un método que aplique un descuento sobre su precio

public class Productor {

    private String name;
    private double price;


    //contructor 
    public Productor(String name, double price){
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    
    
    //metodo para mostrar los valores
    public void mostrarDatos(){
        System.out.println("Producto: "+ name);
        System.out.println("Precio: "+ price);
    }


    //metodo para aplicar descuento
    public void AplicarDesdecuento(double porcentaje){
        if(porcentaje < 0 || porcentaje > 100){
            System.out.println("Porcentaje inválido");
            return;
        }
        else
        {
            double aplicarDescuento = (porcentaje / 100) * price; 
            System.out.println("Aplicando un descuento de " +porcentaje +"% ");
            price -= aplicarDescuento;
            System.out.println("Total a pagar: "+ price);
        }

        
        if(porcentaje < 0 || porcentaje > 100){
            System.out.println("❌ Porcentaje inválido");
            return;
        }
    
        double aplicarDescuento = (porcentaje / 100) * price;
        double nuevoPrecio = price - aplicarDescuento;
    
        System.out.println(String.format("✅ Aplicando un descuento de %.1f%%", porcentaje));
        System.out.println(String.format("💸 Monto descontado: $%.2f", aplicarDescuento));
        System.out.println(String.format("🧾 Total a pagar: $%.2f", nuevoPrecio));
    
        price = nuevoPrecio;
        
    }



    //metodo principal
    public static void main(String[] args) {

        //instancia de clase y creacion de objeto
        var producto = new Productor("Lenovo legion Gen-5", 1455);
        producto.mostrarDatos();
        producto.AplicarDesdecuento(10);
        

        System.out.println("\nLuego del descuento");
        producto.mostrarDatos();
        
    }

}
