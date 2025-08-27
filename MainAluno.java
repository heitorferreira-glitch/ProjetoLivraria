public class MainAluno {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Maria";
        aluno1.matricula = 123;
        aluno1.notaAv1 = 8.0;
        aluno1.notaAv2 = 6.5;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "João";
        aluno2.matricula = 456;
        aluno2.notaAv1 = 5.0;
        aluno2.notaAv2 = 6.0;

        aluno1.mostrarDados();
        aluno1.verificarAprovacao();

        aluno2.notaAv2 = 7.5; // atualização da nota
        aluno2.mostrarDados();
        aluno2.verificarAprovacao();
    }
}
