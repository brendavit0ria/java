package fundamentos.Condicoes;
import java.util.Scanner;

public class ScannerDoUsuario {
    public static void main(String[] args) {

        /*
        Scanner = é um jeito de trazer o usuário para dentro da aplicação
        objetivo: o usuário vai criar um ninja e vamos validar o dado
        */

        // abrir o Scanner
        Scanner caixaDeTexto = new Scanner(System.in);

        // receber o nome do ninja
        System.out.println("Escreva aqui o nome do ninja: ");
        String nomeDoNinja = caixaDeTexto.nextLine();
        System.out.println("O nome do ninja é: " + nomeDoNinja);

        // receber a idade do ninja
        System.out.println("Escreva aqui a idade do seu ninja: ");
        int idadeNinja = caixaDeTexto.nextInt();
        System.out.println("A idade do ninja é: " + idadeNinja + " anos");

        // tratamento de dados
        if(idadeNinja >= 18) {
            System.out.println("Esse ninja já é maior de idade e pode ir para missões fora da aldeia");
        } else {
            System.out.println("Esse ninja é muito novo ainda, precisa treinar mais antes de sair da vila ");
        }

        // fechar sempre o Scanner
        caixaDeTexto.close();
    }
}