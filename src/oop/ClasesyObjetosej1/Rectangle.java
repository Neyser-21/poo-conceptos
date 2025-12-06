package oop.ClasesyObjetosej1;
//area = base * altura / 2
//perimetro = lado1 + lado2 + lado3
public class Rectangle {
    private int base; 
    private int altura;

    //constructor
    public Rectangle(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    //getter y setter (base)
    public int getBase() {
        return base;
    }
    public void setBase(int base) {
        this.base = base;
    }

    //getter y setter (altura)
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }

    //calcular area
    public void calcularArea(){
        int area = (base * altura);
        System.out.println("Area: "+ area);
    }  

    //calular perimetro
    public int calcularPerimetro(){
        //int perimetro = 0;
        return (base + altura) * 2;
        //System.out.println("Perimetro: "+ perimetro);
    }
    
    public static void main(String[] args) {
        Rectangle rectangulo = new Rectangle(12, 16);

        System.out.println("Rectangulo de base: "+ rectangulo.getBase() + " cm y Altura: "+ rectangulo.getAltura()+" cm");
        rectangulo.calcularArea();
        //rectangulo.calcularPerimetro();
        System.out.println("Perimetro: "+ rectangulo.calcularPerimetro());
    }
}
