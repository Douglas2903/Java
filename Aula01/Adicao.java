package Aula01;

import java.util.Scanner;

public class Adicao {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int num1, num2, soma;

        System.out.println("Digite o primeiro número: ");
        num1 = input.nextInt();

        System.out.println("Digite o segundo número: ");
        num2 = input.nextInt();

        soma = num1 + num2;
        System.out.printf("Soma: %d", soma);

        input.close();
    }
}
