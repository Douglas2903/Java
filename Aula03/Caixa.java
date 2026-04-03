package Aula03;

import java.util.Scanner;

public class Caixa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double n, valor_total;
        int soma = 0;
        do{
            System.out.print("Digite o valor da mercadoria (0 para): ");
            n = input.nextDouble();
            if (n != 0){
                soma += n;
            }
        }while(n != 0);

        if (soma < 50){
            valor_total = soma * 0.95;
        }else if(soma < 100){
            valor_total = soma * 0.9;
        }else if(soma < 200){
            valor_total = soma * 0.85;
        }else{
            valor_total = soma * 0.8;
        }

        System.out.printf("O valor total da compra foi %.2f", valor_total);
        input.close();
    }
}
