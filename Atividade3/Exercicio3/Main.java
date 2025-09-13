package Atividade3.Exercicio3;

public class Main {
  public static void main(String[] args) {
    ContaBancaria conta1 = new ContaBancaria(40028922, 100);

    conta1.depositar(100);
    System.out.println(conta1.getSaldo());

    conta1.sacar(50);
    System.out.println(conta1.getSaldo());
  }
 
  
}
