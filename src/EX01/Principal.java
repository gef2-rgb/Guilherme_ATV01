package EX01;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int X, Y, maior;

        System.out.print("Digite o primeiro numero: ");
        X = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        Y = entrada.nextInt();

        maior = (X>Y) ? X : Y;

        System.out.printf("O maior numero e %d\n", maior);

    }

}