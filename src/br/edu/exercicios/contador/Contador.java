package br.edu.exercicios.contador;

import java.util.Locale;
import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        System.out.println("Simulando um contador! ");

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("Digite o primeiro paramêtro: ");
        int primeiroParametro = scanner.nextInt();

        System.out.println("Digite o segundo paramêtro: ");
        int segundoParametro = scanner.nextInt();

        try {
            contar(primeiroParametro, segundoParametro);

        } catch (ParametrosInvalidosException e) {
            //throw new RuntimeException(e);
            System.out.println("O segundo paramêtro deve ser maior que o primeiro");
        }

    }

    static void contar(int primeiroParametro, int segundoParametro) throws ParametrosInvalidosException {
        if (primeiroParametro > segundoParametro) {
            throw new ParametrosInvalidosException();
        }
        int resultado = segundoParametro - primeiroParametro;
            for (int i = 0; i < resultado; i++) {
                System.out.println("nº: " + (i + 1) + " incrementado");

        }
    }
}