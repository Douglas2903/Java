package Aula04;

public class ContaCorrente {
    private int numeroConta;
    private String titular;
    private double saldo;

    public ContaCorrente(int numeroConta, String titular, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
            System.out.println("Saldo invalido!");
        }
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo(){
        return saldo;
    }

    public void setTitular(String nome){
        if (nome == null || nome.trim().isEmpty()){
            System.out.println("Informe o titular");
        }else{
            this.titular = nome;
        }
    }

    public String getTitular(){
        return titular;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.print("Valor de deposito invalido!\n");
        } else {
            saldo += valor;
        }
    }

    public void saque(double valor){
        if (valor > saldo){
            System.out.print("Saldo insuficiente!\n");
        }else{
            saldo -= valor;
        }
    }

    public void verDados(){
        System.out.println("========================================");
        System.out.println("Conta  : " + getNumeroConta());
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo  : " + getSaldo());
        System.out.print("========================================");
    }
}
