//Calculadora IMC
import java.util.Scanner;

public class prac {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su peso en kg: ");
        double peso = scanner.nextDouble();

        System.out.print("Ingrese su altura en metros: ");
        double altura = scanner.nextDouble();

        double imc = peso / (altura * altura);

        System.out.printf("Su índice de masa corporal (IMC) es: %.2f\n", imc);

        if (imc < 18.5) {
            System.out.println("Categoría: Bajo peso");
        } else if (imc >= 18.5 && imc < 25) {
            System.out.println("Categoría: Peso normal");
        } else if (imc >= 25 && imc < 30) {
            System.out.println("Categoría: Sobrepeso");
        } else {
            System.out.println("Categoría: Obesidad");
        }

        scanner.close();
    }
}
