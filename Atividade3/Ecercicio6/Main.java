package Atividade3.Ecercicio6;

public class  Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(5);

        Livro l1 = new Livro("Livro A", "Autor 1");
        Livro l2 = new Livro("Livro B", "Autor 2");
        Livro l3 = new Livro("Livro C", "Autor 3");

        biblioteca.adicionarLivro(l1);
        biblioteca.adicionarLivro(l2);
        biblioteca.adicionarLivro(l3);

        biblioteca.mostrarLivros();

        biblioteca.emprestarLivro("Livro B");
        biblioteca.mostrarLivros();

        biblioteca.devolverLivro("Livro B");
        biblioteca.mostrarLivros();
    }
}
