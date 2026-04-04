package Aula04;

public class Circulo{
    private double raio;

    public Circulo(double r){
        setRaio(r);
    }

    public void setRaio(double r){
        if (r < 0){
            System.out.println("O raio nao pode ser negativo.");
        }else{
            raio = r;
        }
    }

    public double getRaio(){
        return raio;
    }

    public double diametroCirculo(){
        return 2 * raio;
    }

    public double areaCirculo(){
        return Math.PI * Math.pow(raio, 2);
    }

    public double circunferenciaCirculo(){
        return 2 * Math.PI * raio;
    }

    public void exibeDados(){
        System.out.println("Raio: " + getRaio());
        System.out.printf("Diametro: %.2f\n", diametroCirculo());
        System.out.printf("Circunferencia: %.2f\n", circunferenciaCirculo());
        System.out.printf("Area: %.2f\n", areaCirculo());
    }
}