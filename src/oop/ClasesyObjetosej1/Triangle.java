package oop.ClasesyObjetosej1;

//Crea una clase Rectangle con métodos para calcular el área y el perímetro.
public class Triangle {
    private double area;
    private int perimetro;

    //los atributos pudieron ser base y altura pero el resultado de esto es correcto xd
    
    //conatructor
    public Triangle(double area, int perimetro) {
        this.area = area;
        this.perimetro = perimetro;
    }

    
    //setter y getter del area
    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }


    //setter y getter del perimetro
    public double getPerimetro() {
        return perimetro;
    }

    public void setPerimetro(int perimetro) {
        this.perimetro = perimetro;
    }


    //calcular el area 
    public double CalcularArea(double base, double altura){
        //double resultado = 0;
        return this.area = (base * altura) / 2;
    }
    
    //calcular perimetro
    public int calcularPerimetro(int ladoA, int ladoB, int ladoC){
        return this.perimetro = (ladoA + ladoB + ladoC);
    }

    public static void main(String[] args) {
        
        var rectangulo = new Triangle(0, 0);

        //rectangulo.setArea();
        double area = rectangulo.CalcularArea(10, 15);
        int perimetro = rectangulo.calcularPerimetro(10, 15, 12);

        System.out.println("Área: "+ area);
        System.out.println("Perimetro "+ perimetro);
    }

}
