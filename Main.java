import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Livro> biblioteca = new ArrayList<>();
        
        biblioteca.add(new Livro("Java para Iniciantes", "Herbert Schildt"));
        biblioteca.add(new Livro("Codigo Limpo", "Robert C. Martin"));
        biblioteca.add(new Livro("Estruturas de Dados", "Loiane Groner"));

        System.out.println("--- BEM-VINDO A BIBLIOTECA DO NOAH ---");
        System.out.print("Digite seu nome: ");
        Usuario aluno = new Usuario(leitor.nextLine());

        int opcao = 0;
        while (opcao != 5) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Listar acervo");
            System.out.println("2 - Pegar livro");
            System.out.println("3 - Ver meus livros");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            
            opcao = leitor.nextInt();
            leitor.nextLine(); 

            if (opcao == 1) {
                System.out.println("\n--- ACERVO ---");
                for (int i = 0; i < biblioteca.size(); i++) {
                    System.out.println(i + " - " + biblioteca.get(i).getTitulo() + " " + (biblioteca.get(i).isDisponivel() ? "[LIVRE]" : "[EMPRESTADO]"));
                }
            } else if (opcao == 2) {
                System.out.print("Numero do livro: ");
                int index = leitor.nextInt();
                if (index >= 0 && index < biblioteca.size()) {
                    aluno.adicionarLivro(biblioteca.get(index));
                }
            } else if (opcao == 3) {
                aluno.listarMeusLivros();
            } else if (opcao == 4) {
                System.out.print("Qual o numero do livro que deseja devolver? ");
                int index = leitor.nextInt();
                if (index >= 0 && index < biblioteca.size()) {
                    aluno.devolverLivro(biblioteca.get(index));
                }
            }
        }
        System.out.println("Ate logo, " + aluno.getNome() + "!");
        leitor.close();
    }
}