package Aula03;

import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, i, f = 1;

        do{
            System.out.print("Digite um numero n>=0: ");
            n = input.nextInt();
        }while(n < 0);

        i = n;

        for(i = n; i > 0; i--){
            f *= i;
        }

        System.out.println("Fatorial: " + f);

        input.close();
    }
}
