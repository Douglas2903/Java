package Aula01;

import java.util.Scanner;

public class Temperatura{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double f, c;

        System.out.print("Digite a temperatura em Fahrenheit: ");
        f = input.nextDouble();

        c = (f - 32) * 5 / 9;

        System.out.printf("A temperatura convertida em Celsius: %.1f", c);
        input.close();
    }
}