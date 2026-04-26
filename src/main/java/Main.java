import dao.AlunoDAO;
import model.Aluno;

import java.util.Scanner;

public class Main {

    public static final String BD = "Banco de Dados";
    public static final String PROG = "Programacao";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlunoDAO dao = new AlunoDAO();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Buscar por turma");
            System.out.println("3 - Atualizar nota");
            System.out.println("4 - Remover aluno");
            System.out.println("5 - Substituir aluno");
            System.out.println("6 - Calcular médias");
            System.out.println("0 - Sair");

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Matrícula: ");
                    String mat = sc.nextLine();

                    System.out.print("Turma: ");
                    String turma = sc.nextLine();

                    dao.inserirAluno(new Aluno(nome, mat, turma, 0.0, 0.0));
                    break;

                case 2:
                    System.out.print("Turma: ");
                    dao.buscarPorTurma(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Matrícula: ");
                    String m = sc.nextLine();

                    System.out.print("Disciplina (Banco de Dados ou Programacao): ");
                    String d = sc.nextLine();

                    if (d.equalsIgnoreCase("Banco de Dados")) {
                        d = BD;
                    } else if (d.equalsIgnoreCase("Programacao") || d.equalsIgnoreCase("Programação")) {
                        d = PROG;
                    } else {
                        System.out.println("Disciplina inválida!");
                        break;
                    }

                    System.out.print("Nova nota: ");
                    double nota = sc.nextDouble();
                    sc.nextLine();

                    dao.atualizarNota(m, d, nota);
                    break;

                case 4:
                    System.out.print("Matrícula: ");
                    dao.removerAluno(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Matrícula do aluno a substituir: ");
                    String matOld = sc.nextLine();

                    dao.substituirAluno(matOld,
                            new Aluno("Aluno Novo", matOld, "ADS-2023", 10.0, 10.0));
                    break;

                case 6:
                    dao.calcularMedia();
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}