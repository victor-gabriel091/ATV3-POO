package Atividade3.Ecercicio6;

public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
        }
    }

    public void devolver() {
        disponivel = true;
    }
}

class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equals(titulo) && livros[i].isDisponivel()) {
                livros[i].emprestar();
                break;
            }
        }
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equals(titulo)) {
                livros[i].devolver();
                break;
            }
        }
    }

    public void mostrarLivros() {
        for (int i = 0; i < contador; i++) {
            System.out.println("Título: " + livros[i].getTitulo() +
                    " - " + (livros[i].isDisponivel() ? "Disponível" : "Emprestado"));
        }
    }
}
