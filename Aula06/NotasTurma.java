package Aula06;

import java.util.Scanner;

public class NotasTurma {
    public static void main(String[] args) {
        final int ALUNOS = 5;
        final int PROVAS = 2;

        int lin, col;
        double media;

        double notas[][] = new double[ALUNOS][PROVAS];
        double medias[] = new double[ALUNOS]; // <-- armazenar médias
        double somaTurma = 0;

        Scanner entrada = new Scanner(System.in);

        // Entrada de dados
        for(lin = 0; lin < ALUNOS; lin++){
            System.out.printf("\nDigite as notas do %do aluno: ", lin+1);
            for(col = 0; col < PROVAS; col++){
                notas[lin][col] = entrada.nextDouble();
            }
        }

        // Cálculo das médias dos alunos
        for(lin = 0; lin < ALUNOS; lin++){
            media = 0;

            for(col = 0; col < PROVAS; col++){
                media += notas[lin][col];
            }

            medias[lin] = media / PROVAS;
            somaTurma += medias[lin];
        }

        // Média da turma
        double mediaTurma = somaTurma / ALUNOS;

        System.out.println();
        System.out.printf("Media da turma: %2.2f\n", mediaTurma);
        System.out.println("\nNotas e Medias");

        // Impressão com comparação
        for(lin = 0; lin < ALUNOS; lin++){
            System.out.printf("\nAluno %d: ", lin + 1);

            for(col = 0; col < PROVAS; col++){
                System.out.printf("%2.2f ", notas[lin][col]);
            }

            System.out.printf(" - Media %2.2f - ", medias[lin]);

            if (medias[lin] > mediaTurma) {
                System.out.println("Acima da media");
            } else if (medias[lin] < mediaTurma) {
                System.out.println("Abaixo da media");
            } else {
                System.out.println("Na media");
            }
        }

        entrada.close();
    }
}