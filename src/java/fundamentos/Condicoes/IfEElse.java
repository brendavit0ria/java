package fundamentos.Condicoes;

public class IfEElse {
    public static void main(String[] args) {

        /*
        IF e ELSE - Condicoes
        ELSE IF
        Objetivo: passar o ninja de nivel de acordo com o numero de missoes
         */

        // ninja naruto
        String name = "Naruto Uzumaki";
        String rack;
        int idade = 16;
        boolean horake = false;
        short numeroDeMissoes = 20;

        if (numeroDeMissoes == 10 && idade > 15) {
            System.out.println("Rack: Chunnin");
        } else if (numeroDeMissoes >= 20) {
            System.out.println("Rack: Jounin");
        }else {
            System.out.println("Rack: Gennim");
        }
    }
}
