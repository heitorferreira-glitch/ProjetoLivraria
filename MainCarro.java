public class MainCarro {
    public static void main(String[] args) {
        // Criando primeiro carro
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

        // Criando segundo carro
        Carro carro2 = new Carro();
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2018;

        // Exibindo informações
        carro1.mostrarInfo();
        carro1.ligar();

        carro2.mostrarInfo();
        carro2.ligar();

        // Alterando atributos do segundo carro
        carro2.modelo = "HR-V";
        carro2.ano = 2022;

        System.out.println("\n--- Após atualização ---");
        carro2.mostrarInfo();
        carro2.ligar();
    }
}
