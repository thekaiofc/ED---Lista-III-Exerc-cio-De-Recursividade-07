package View;

import java.util.Scanner;
import Controller.SomaDigitos;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        // Tratamento de número negativo fora da recursão
        if (numero < 0) {
            numero = numero * -1;
        }

        SomaDigitos controller = new SomaDigitos();

        int resultado = controller.somaDigitos(numero);

        System.out.println("Soma dos dígitos: " + resultado);

        sc.close();
    }
}