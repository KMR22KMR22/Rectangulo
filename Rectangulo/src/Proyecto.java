import java.util.Scanner;

public class Proyecto {
    public static void main(String[] args) {

        System.out.println("Dime la base");
        double base = (new Scanner(System.in)).nextDouble();
        System.out.println("Dime la altura");
        double altura = (new Scanner(System.in)).nextDouble();

        Rectangulo rect  = new Rectangulo(base, altura);

        System.out.println("El area es : " + rect.calcularArea());
        System.out.println("El perimetro es : " + rect.calcularPerimetro());


    }
}
