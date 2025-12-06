package oop.ClasesyObjetosej1;
//Crea una clase Student con atributo score y un método que diga si aprobó (mayor o igual a 60)
public class Student {
    private double score;

    public Student(double score) {
        //this.score = score;
        this.setScore(score);
    }

    //getter y setter
    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if(score > 0 && score <= 100){
            this.score = score;
        }else{
            System.out.println("Record no valido");
        }
        
    }

    public void mostrarEstado(){
        if(score >= 60){
            System.out.println("Aprobado");
        }else{
            System.out.println("Reprobado");
        }
    }
//
    public boolean EstarAprobado(){
        return score >= 60;
// // if (score < 0 || score > 100) {
// // return false; // o podrías lanzar una excepción si quieres
// // }
// // return score >= 60;
    }//

    public static void main(String[] args) {
        Student estudiante = new Student(0);
       // estudiante.mostrarEstado();

        estudiante.setScore(10);
        System.out.println("Su estado academico actual es: ");
       estudiante.mostrarEstado();

        if(estudiante.EstarAprobado()){
            System.out.println("¡Felicidades!");
        }
        else{
            System.out.println("Necesitas Mejorar");
        }
    }

}
