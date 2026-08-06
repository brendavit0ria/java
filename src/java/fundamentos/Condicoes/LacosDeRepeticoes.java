package fundamentos.Condicoes;

public class LacosDeRepeticoes {
    public static void main(String[] args) {

        /*
        laços de repetição: são estruturas que executam um bloco de código
        várias vezes, até que a condição definida seja falsa ou o número
        de repetições desejado seja atingido.

        principais laços de repetição:
        - while
        - for
        */

        /*
        WHILE

        sintaxe:
        while (condicao) {
            // tudo aqui será executado enquanto a condição for verdadeira
        }
        */

        int numeroDeClone = 0;
        int numeroMaximoDeClone = 40;

        while (numeroDeClone <= numeroMaximoDeClone) {
            numeroDeClone++;
            System.out.println("O Naruto fez um clone das sombras " + numeroDeClone);
        }

        // FOR
        // É utilizado quando já sabemos quantas vezes o código será repetido.
        for (int i = 0; i <= numeroMaximoDeClone; i++) {
            System.out.println("O Naruto esta se clonando e ja se clonou " + numeroDeClone);
        }
    }
}