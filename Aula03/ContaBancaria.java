package Aula03;

import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, soma = 0, num, d;

        System.out.print("Digite o numero da conta: ");
        n = input.nextInt();
        num = n;

        while (n != 0) {
            soma += n % 10;
            n /= 10;
        }

        d = soma % 10;

        System.out.printf("O numero da conta eh %06d-%d", num, d);
        input.close();
    }
}
