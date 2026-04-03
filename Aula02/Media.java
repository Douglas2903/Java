package Aula02;

import java.util.Scanner;

public class Media {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double p1, p2, media;

        System.out.print("Digite as duas notas: ");
        p1 = input.nextDouble();
        p2 = input.nextDouble();
        media = (p1 + p2) / 2;

        if (media >= 6){
            System.out.printf("Aprovado com media: %.1f", media);
        }else if (media >= 4){
            System.out.printf("Recuperacao com media: %.1f", media);
        }else{
            System.out.printf("Reprovado com media: %.1f", media);
        }

        input.close();
    }
}
