package operacoes;

import java.util.Scanner;

public class Operacoes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===CALCULADORA===");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Primeiro numero: ");
                double n1 = sc.nextDouble();

                System.out.print("Segundo numero: ");
                double n2 = sc.nextDouble();

                switch (opcao) {
                    case 1:
                        System.out.println("Resultado: " + (n1 + n2));
                        break;
                    case 2:
                        System.out.println("Resultado: " + (n1 - n2));
                        break;
                    case 3:
                        System.out.println("Resultado: " + (n1 * n2));
                        break;
                    case 4:
                        if (n2 != 0) {
                            System.out.println("Resultado: " + (n1 / n2));
                        } else {
                            System.out.println("Erro: Divisao por zero!");
                        }
                        break;
                }
            } else if (opcao == 0) {
                System.out.println("Fim do programa");
            } else {
                System.out.println("Opcao invalida");
            }
        }

        sc.close();

    }

}
