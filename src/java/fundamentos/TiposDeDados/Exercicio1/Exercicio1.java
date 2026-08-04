package fundamentos.TiposDeDados.Exercicio1;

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
        String nomeNinja = "Naruto Uzumaki";
        int idadeNinja = 16;
        String missao = "Proteção de Tazuna";
        String dificuldade = "Rank C";
        boolean missaoConcluida = false;

        System.out.println("______________________________________________________");

        System.out.println("Nome do ninja: " + nomeNinja);
        System.out.println("Idade do ninja: " + idadeNinja);
        System.out.println("Missao: " + missao);
        System.out.println("Dificuldade: " + dificuldade);
        System.out.println("Missao Concluida: " + missaoConcluida);

        // ninja2
         String nomeNinja2 = "Sasuke Uchiha";
         int idadeNinja2 = 19;
         String missao2 = "Resgate de Sasuke";
         String dificuldade2 = "Rank B";
         boolean missaoConcluida2 = true;

        System.out.println("______________________________________________________");

        System.out.println("Nome do ninja: " + nomeNinja2);
        System.out.println("Idade do ninja: " + idadeNinja2);
        System.out.println("Missao: " + missao2);
        System.out.println("Dificuldade: " + dificuldade2);
        System.out.println("Missao Concluida: " + missaoConcluida2);

        // ninja3
        String nomeNinja3 = "Kakashi Hatake";
        int idadeNinja3 = 20;
        String missao3 = "Encontrar a Tora";
        String dificuldade3 = "Rank D";
        boolean missaoConcluida3 = false;

        System.out.println("______________________________________________________");

        System.out.println("Nome do ninja: " + nomeNinja3);
        System.out.println("Idade do ninja: " + idadeNinja3);
        System.out.println("Missao: " + missao3);
        System.out.println("Dificuldade: " + dificuldade3);
        System.out.println("Missao Concluida: " + missaoConcluida3);

        System.out.println("______________________________________________________");


        if (idadeNinja >=  15) {
            System.out.println("Concluida");
        }else if (dificuldade.equals("Rank C") || dificuldade.equals("Rank D")) {
            System.out.println("Concluida");
        }else {
            System.out.println("Nao Concluida");
        }
    }
}
