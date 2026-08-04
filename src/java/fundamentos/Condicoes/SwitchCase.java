package fundamentos.Condicoes;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        /*
        Switch Case: serve para gerar casos específicos.
        objetivo: pedir para o usuário escolher entre os ninjas.
         */

        // pedir para o usuário
        Scanner scanner = new Scanner(System.in); // System.in → entrada → recebe informações do teclado

        // mostrar opções para o usuário
        System.out.println("Escolha um personagem:");
        System.out.println("1 - Naruto Uzumaki");
        System.out.println("2 - Sasuke Uchiha");
        System.out.println("3 - Sakura Haruno");

        // pedir para o usuário escolher uma das opções
        int escolhaDoUsuario = scanner.nextInt();

        System.out.println("Você digitou o número: " + escolhaDoUsuario);

        // reação ao escolher um personagem

        // quando o usuário escolher uma coisa, vamos fazer uma ação
        switch (escolhaDoUsuario) {
            // caso
            case 1:
                System.out.println("Você escolheu o Naruto Uzumaki o proximo hokage.");
                // para
                break;
            case 2:
                System.out.println("Você escolheu o Sasuke Uchiha, o ninja mais revoltado.");
                break;
            case 3:
                System.out.println("Você escolheu a Sakura Haruno, a personagem feminina mais legal.");
                break;
                // executado quando nenhum dos case corresponde ao valor informado
            default:
                System.out.println("Você não digitou uma resposta válida. Tente novamente.");
        }

        // fecha a caixa
        scanner.close();
    }
}
