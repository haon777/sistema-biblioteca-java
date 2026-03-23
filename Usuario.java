import java.util.ArrayList;

public class Usuario {
    private String nome;
    private ArrayList<Livro> meusLivros; // Isso é uma ASSOCIAÇÃO entre classes

    public Usuario(String nome) {
        this.nome = nome;
        this.meusLivros = new ArrayList<>();
    }

    // Método para pegar um livro (conversa com a classe Livro)
    public void adicionarLivro(Livro livro) {
        if (livro.isDisponivel()) {
            livro.emprestar();
            meusLivros.add(livro);
            System.out.println(">>> Sucesso: Livro adicionado a conta de " + nome);
        } else {
            System.out.println(">>> Erro: Este livro ja esta com outra pessoa.");
        }
    }

    // Método para devolver um livro
    public void devolverLivro(Livro livro) {
        if (meusLivros.contains(livro)) {
            livro.devolver();
            meusLivros.remove(livro);
            System.out.println(">>> Sucesso: Livro removido da sua conta.");
        } else {
            System.out.println(">>> Erro: Voce nao possui este livro.");
        }
    }

    public void listarMeusLivros() {
        System.out.println("\n--- LIVROS COM " + nome.toUpperCase() + " ---");
        if (meusLivros.isEmpty()) {
            System.out.println("Nenhum livro no momento.");
        } else {
            for (Livro l : meusLivros) {
                System.out.println("- " + l.getTitulo() + " (Emprestado em: " + l.getDataEmprestimo() + ")");
            }
        }
    }

    // Getters
    public String getNome() {
        return nome;
    }
}
