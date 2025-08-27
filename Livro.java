
class Livro {
    // Atributos
    String titulo;
    int numeroPaginas;
    int anoPublicacao;
    double preco;

    // Métodos
    void mostrarDados() {
        System.out.println("Título: " + titulo);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("Ano de publicação: " + anoPublicacao);
        System.out.println("Preço: R$ " + preco);
        System.out.println("-----------------------------");
    }

    void aplicarDesconto(double percentual) {
        preco = preco - (preco * percentual / 100);
    }
}

// Classe principal
public class ProjetoLivraria {
    public static void main(String args[]) {
        
        // Instanciação do primeiro objeto
        Livro obj1 = new Livro();
        obj1.titulo = "Java Básico";
        obj1.numeroPaginas = 250;
        obj1.anoPublicacao = 2020;
        obj1.preco = 59.90;

        // Instanciação do segundo objeto
        Livro obj2 = new Livro();
        obj2.titulo = "Programação Avançada";
        obj2.numeroPaginas = 500;
        obj2.anoPublicacao = 2022;
        obj2.preco = 120.00;

        // Impressão dos atributos
        System.out.println("=== Dados do Livro 1 ===");
        obj1.mostrarDados();

        System.out.println("=== Dados do Livro 2 ===");
        obj2.mostrarDados();

        // Alteração de atributos
        obj1.preco = 49.90; // alterando o preço
        obj2.titulo = "Java Avançado"; // alterando o título

        // Invocação dos métodos
        obj1.aplicarDesconto(10); // aplica 10% de desconto
        obj2.aplicarDesconto(20); // aplica 20% de desconto

        System.out.println("=== Após alterações e descontos ===");
        obj1.mostrarDados();
        obj2.mostrarDados();
    }
}
