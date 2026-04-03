package Aula02;

import java.util.Scanner;

public class NumeroPar {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n;

        System.out.print("Digite um numero: ");
        n = input.nextInt();

        System.out.print("O numero " + n + " eh " + (n % 2 == 0 ? "par":"impar"));
        input.close();
    }
}
