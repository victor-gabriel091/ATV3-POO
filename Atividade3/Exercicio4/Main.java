package Atividade3.Exercicio4;

public class Main{
  public static void main(String[] args) {
   Produto p1 = new Produto();
  p1.setNome("geladeira"); 

  p1.setPreco(-2000);

  System.out.println("Produto: " + p1.getNome() + ", " + "seu preco é de: " + p1.getPreco());

   p1.setPreco(2000);

  System.out.println("Produto: " + p1.getNome() + ", " + "seu preco é de: " + p1.getPreco());


  }
 
}
