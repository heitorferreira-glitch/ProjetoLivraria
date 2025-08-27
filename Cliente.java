public class Cliente {
    String nome;
    String email;
    int idade;

    void mostrarCliente() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Idade: " + idade);
    }

    void comprarLivro(String titulo) {
        System.out.println(nome + " comprou o livro: " + titulo);
    }
}
