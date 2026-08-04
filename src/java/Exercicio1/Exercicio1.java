package Exercicio1;

/* crie um programa que represente três ninjas da Vila da Folha (Konoha) de "Naruto" e suas respectivas missões | OK

cada ninja tem um nome, uma idade e uma missão atribuída a ele, com o nome da missão, nível de dificuldade e status de conclusão | OK

DICAS EXTRAS
identifique os tipos de dados que você vai precisar. Ex: String, int | OK
crie variáveis por exemplo, String nomeNinja1 = "Naruto"; para o nome de um ninja) | OK
imprima os dados: Use System.out.println para mostrar as informações | OK
 */

public class Exercicio1 {
    public static void main(String[] args) {

        // ninja1
        String nomeNinja1 = "Naruto Uzumaki";
        int idadeNinja1 = 14;
        String missao1 = "Proteção de Tazuna";
        String dificuldade1 = "Rank C";
        boolean missaoConcluida1 = false;

        System.out.println(nomeNinja1);

        // ninja2
         String nomeNinja2 = "Sasuke Uchiha";
         int idadeNinja2 = 19;
         String missao2 = "Resgate de Sasuke";
         String dificuldade2 = "Rank B";
         boolean missaoConcluida2 = true;

        System.out.println(nomeNinja2);

        // ninja3
        String nomeNinja3 = "Kakashi Hatake";
        int idadeNinja3 = 20;
        String missao3 = "Encontrar a Tora";
        String dificuldade3 = "Rank D";
        boolean missaoConcluida3 = false;

        System.out.println(nomeNinja3);

        if (idadeNinja1 >=  15) {
            System.out.println("Concluida");
        }else if (dificuldade1.equals("Rank C") || dificuldade1.equals("Rank D")) {
            System.out.println("Concluida");
        }else {
            System.out.println("Nao Concluida");
        }
    }
}
