public class MainConta {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.numeroConta = "001";
        conta1.titular = "Maria";
        conta1.saldo = 500.0;

        ContaBancaria conta2 = new ContaBancaria();
        conta2.numeroConta = "002";
        conta2.titular = "João";
        conta2.saldo = 300.0;

        conta1.depositar(200);
        conta1.sacar(100);
        conta1.consultarSaldo();

        conta2.depositar(150);
        conta2.sacar(400);
        conta2.consultarSaldo();
    }
}
