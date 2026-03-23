import java.time.LocalDate;

public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;
    private LocalDate dataEmprestimo; // Nova variável para guardar a data

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }

    // Métodos de Ação
    public void emprestar() {
        if (disponivel) {
            this.disponivel = false;
            this.dataEmprestimo = LocalDate.now(); // Pega a data atual do sistema
            System.out.println(">>> Sucesso: O livro '" + titulo + "' foi emprestado em " + dataEmprestimo);
        } else {
            System.out.println(">>> Erro: O livro '" + titulo + "' ja esta emprestado.");
        }
    }

    public void devolver() {
        this.disponivel = true;
        this.dataEmprestimo = null; // Limpa a data ao devolver
        System.out.println(">>> Sucesso: Voce devolveu o livro '" + titulo + "'.");
    }
}