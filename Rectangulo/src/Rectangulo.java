import java.util.Scanner;

public class Rectangulo {

    //Atributos
    private double base;
    private double altura;


    //Getter Setter y Constructor  Get:accede Set:modifica

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    //constructores

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }


    //funciones

    public double calcularArea () {

        return this.base * this.altura;
    }
    public double calcularPerimetro () {

        return (this.base + this.altura) * 2;
    }

}
