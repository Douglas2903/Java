package Aula01;

import java.util.Scanner;

public class TiposDistintos {
    public static void main(String[] args){
        Scanner inputString = new Scanner(System.in);
        Scanner inputInt = new Scanner(System.in);
        Scanner inputDouble = new Scanner(System.in);

        String nome;
        int idade;
        double salario;

        System.out.print("Digite seu nome: ");
        nome = inputString.nextLine();

        System.out.print("Digite sua idade: ");
        idade = inputInt.nextInt();

        System.out.print("Digite o salario: ");
        salario = inputDouble.nextDouble();

        System.out.print("\nDados lidos:\n");

        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Idade: %d\n", idade);
        System.out.printf("Salario: %9.2f\n", salario);

        inputInt.close();
        inputDouble.close();
        inputString.close();
    }
}
