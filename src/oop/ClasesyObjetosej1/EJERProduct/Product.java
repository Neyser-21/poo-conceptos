package oop.ClasesyObjetosej1.EJERProduct;

public class Product {
    private String name;
    private double price;

    // Constructor
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    //getter y setter (Nombre producto)
    public String getName(){
        return name;
    } 
    
    public void setName(String name){
        this.name = name;
    }
    //getter y setter (Nombre Precio)
    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price = price;
    }

    // Método para aplicar descuento
    public void applyDiscount(double porcentage) {
        if (porcentage < 0 || porcentage > 100) {
            System.out.println("Porcentaje de descuento inválido.");
            return;
        }
        double discountAmount = price * (porcentage / 100);
        price -= discountAmount;
    }

    // Método para mostrar la información del producto 
    public void displayInfo() {
        System.out.println("Producto: " + name);
        System.out.println("Precio: $" + String.format("%.2f", price));
    }

    // Método principal para probar la clase
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 1200.00);
        laptop.displayInfo();


        // ✅ Usar setter para cambiar el nombre y el precio
        //laptop.setName("Laptop Gamer");
        //laptop.setPrice(1500.00);
        //
        //System.out.println("\nDespués de actualizar con setters:");
        //System.out.println("Nuevo nombre: " + laptop.getName()); // Usando getter
        //System.out.println("Nuevo precio: $" + laptop.getPrice()); // Usando getter


        laptop.applyDiscount(10); // Aplica un 15% de descuento
        System.out.println("\nDespués del descuento:");
        laptop.displayInfo();
    }
}
