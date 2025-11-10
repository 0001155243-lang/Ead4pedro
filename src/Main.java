import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double nota1;
        double nota2;

        Aluno aluno1 = new Aluno("Pedro dos Santos",24,"TI");

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a nota 1");
        nota1 = sc.nextDouble();

        System.out.println("Digite a nota 2");
        nota2 = sc.nextDouble();

        aluno1.cadastrarNotas(nota1, nota2);
        aluno1.exibirInformacoes();

        Aluno aluno2= new Aluno("Leticia",24,"TI");
        System.out.println("Digite a nota 1");
        nota1 = sc.nextDouble();

        System.out.println("Digite a nota 2");
        nota2 = sc.nextDouble();

        aluno2.cadastrarNotas(nota1, nota2);
        aluno2.exibirInformacoes();


        System.out.println("Fim do programa!");

    }
}
