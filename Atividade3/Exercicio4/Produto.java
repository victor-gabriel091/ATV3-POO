package Atividade3.Exercicio4;

public class Produto {
  private String nome;
  private double preco;

  public void setPreco(double preco) {
    if (preco > 0) {
      this.preco = preco;
    } else {
      System.out.println("Valor inválido");
    }

  }

  public double getPreco() {
    return preco;
  }

  public void setNome(String nome){
    this.nome = nome;
  }

  public String getNome() {
    return nome;
  }
}
