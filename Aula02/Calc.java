package Aula02;

import java.util.Scanner;

public class Calc {
    public static void main(String[] args) {
        Scanner eStr = new Scanner(System.in);
        Scanner eNum = new Scanner(System.in);

        System.out.println("Digite uma expressao:");
        double x = eNum.nextFloat();
        String s = eStr.nextLine();
        double y = eNum.nextDouble();

        char op = s.charAt(0); //Converte o operador de String para caracter
        switch (op) {
            case '+':
                System.out.print("valor = " + (x + y));
                break;
            case '-':
                System.out.print("valor = " + (x - y));
                break;
            case '*':
                System.out.print("valor = " + (x * y));
                break;
            case '/':
                if (y == 0){
                    System.out.print("Impossivel dividir por 0");
                }else{
                    System.out.print("valor = " + (x / y));
                }
                break;
            
            default:
                System.out.print("Operador invalido: " + op);
                break;
        }
        eStr.close();
        eNum.close();
    }
}
