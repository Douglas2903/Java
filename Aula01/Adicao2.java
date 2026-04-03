package Aula01;

import java.util.Scanner;

public class Adicao2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double num1, num2, soma;

        System.out.println("Digite o primerio número: ");
        num1 = input.nextDouble();

        System.out.println("Digite o segundo número:");
        num2 = input.nextDouble();

        soma = num1 + num2;
        System.out.printf("Soma: %5.2f", soma);

        input.close();
    }
}
