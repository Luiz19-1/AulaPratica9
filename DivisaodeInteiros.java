import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisaodeInteiros {
    public static void main(String[] args) {
    while (true) {
        try {
            Scanner inteiros = new Scanner(System.in);
            System.out.println("Digite um dividendo inteiro");
            int dividendo = inteiros.nextInt();
            System.out.println("Digite um divisor inteiro");
            int divisor = inteiros.nextInt();
            double resultado = dividendo / divisor;
            System.out.println("O Resultado da divisao é: " + resultado);
            break;


        } catch (InputMismatchException e) {
            System.out.println("Digite apenas numeros inteiros");

        } catch (ArithmeticException e){
            System.out.println("Não divida por zero");
        }


    }
    }
}