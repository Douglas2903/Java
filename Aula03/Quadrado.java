package Aula03;

import java.util.Scanner;

public class Quadrado {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, cont = 0, quadrado = 0, impar = 1;

        do{
            System.out.print("Digite um numero maior que 0: ");
            n = input.nextInt();
        }while(n <= 0);

        while (cont < n) {
            quadrado += impar;
            impar += 2;
            cont++;
        }

        System.out.printf("Quadrado: %d", quadrado);
        input.close();
    }
}
