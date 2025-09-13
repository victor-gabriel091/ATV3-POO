package Atividade3.Exercicio3;

public class ContaBancaria {
  private int numeroConta;
  private double saldo;

  ContaBancaria(int numeroConta, double saldo) {
    this.numeroConta = numeroConta;
    this.saldo = saldo;
  }

  void depositar(double valor) {
    this.saldo += valor;
  }

  void sacar(double valor) {
    if (saldo > 0) {
      this.saldo -= valor;
    } else {
      System.out.println("Saldo insuficiente");
    }
  }

  public double getSaldo() {
    return saldo;
  }
}
