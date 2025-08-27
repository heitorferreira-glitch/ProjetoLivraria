public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Java Básico";
        livro1.autor = "Samara Souza";
        livro1.preco = 100.0;

        Livro livro2 = new Livro();
        livro2.titulo = "POO Avançado";
        livro2.autor = "João Silva";
        livro2.preco = 150.0;

        Cliente cliente1 = new Cliente();
        cliente1.nome = "Maria";
        cliente1.email = "maria@email.com";
        cliente1.idade = 25;

        livro1.aplicarDesconto(10);
        livro1.mostrarInfo();
        livro2.mostrarInfo();

        cliente1.mostrarCliente();
        cliente1.comprarLivro(livro2.titulo);
    }
}
