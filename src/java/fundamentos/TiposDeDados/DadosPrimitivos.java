package fundamentos.TiposDeDados;

public class DadosPrimitivos {
    public static void main(String[] args) {
        /*
        dados primitivos são tipos de dados que não recebem métodos
        dados primitivos - int, double, float, char, boolean, short.
        objetivo da aula: criar um ninja - naruto
        */

        int age = 16; // valor máximo: 2.147.483.647
        double height = 1.65; // números decimais
        char initial = 'N'; // serve para guardar um único caractere | usa aspas simples
        boolean isAlive = true;
        long initialBalance = 9999999L; // valor máximo: 9.223.372.036.854.775.807 | é o único tipo de dado que utiliza a letra 'L' maiúscula no final do valor

        System.out.println(age);
        System.out.println(initialBalance);
        System.out.println(); // atalho sout
        System.out.println("initialBalance = " + initialBalance); // atalho soutv | mandar uma mensagem com a última variável declarada
    }
}
