package oop.ClasesyObjetosej1;

public class ProductoJavaEjer {
    private String name; 
    private double price;

    //constructor
    public ProductoJavaEjer(String name, double price) {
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

    //metodo para aplicar el descuento
    public void aplicarDescuento(double descuento){ //no funcionaba xq estaba aplicando el descuento como int 
        /*
        El primer ejemplo (EJERProduc) funciona porque usa double y la división conserva decimales. El segundo no funciona porque usa int y la división entera elimina los decimales, dejando el descuento en cero.
         */
        if(descuento < 0 || descuento > 100){
            System.out.println("NO es posible aplicar descuento");
            return;
        }
        else
        {
            double resultado = price * (descuento / 100);
            price -= resultado;
        }

    }

    //mostrar informacion
    public void MostrarInfo(){
        System.out.println("Nombre: "+ name);
        System.out.println("Precio: "+price+"$");
    }

    public static void main(String[] args) {

        var OneLaptop = new ProductoJavaEjer("Azus rog stricx", 1200.00);
        OneLaptop.setPrice(880.99);

        OneLaptop.MostrarInfo();
        OneLaptop.aplicarDescuento(10);

        System.out.println("\nLuego de aplicar descuento");
        OneLaptop.MostrarInfo();
        
    }
}
