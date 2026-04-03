package Aula02;

import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a, b, c;

        System.out.print("Digite o lado 1 do triangulo: ");
        a = input.nextDouble();

        System.out.print("Digite o lado 2 do triangulo: ");
        b = input.nextDouble();

        System.out.print("Digite o lado 3 do triangulo: ");
        c = input.nextDouble();

        if (a + b > c && a + c > b && b + c > a){
            if (a == b && b == c) {
                System.out.print("O triangulo formado eh um equilatero.");
            }else if (a != b && a != c && b != c) {
                System.out.print("O triangulo formado eh um escaleno.");
            }else{
                System.out.print("O triangulo formado eh um isoceles.");
            }
        }else{
            System.out.print("Nao eh possivel formar um triangulo com os valores informados!");
        }

        input.close();
    }
}