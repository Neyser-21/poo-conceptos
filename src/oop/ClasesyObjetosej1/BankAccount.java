package oop.ClasesyObjetosej1;

//Crea una clase BankAccount con atributo balance y un método deposit() que sume el saldo.
public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    //ver cantidad en la cuenta antes del deposito
    //public void mostrarBalance(){
    //    System.out.println("Saldo actual: "+ balance);
    //}
    
    //metodo para sumar el el deposito al saldo
    public void deposit(double saldo){
        //double total = balance + saldo;
        double total = balance += saldo; 
        System.out.println("El nuevo saldo es: "+ total);
    }
    
    public static void main(String[] args) {
        var cuenta = new BankAccount(345.78);

        cuenta.setBalance(125);
        System.out.println("El saldo actual es de: "+cuenta.getBalance());
        
        //cuenta.mostrarBalance();
        cuenta.deposit(123.23);
    }

}
