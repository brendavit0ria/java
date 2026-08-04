package fundamentos.Condicoes;

public class Ternarios {
    public static void main(String[] args) {
        /*
        ternário: são maneiras de reduzir o código.
        */

        short numeroDeMissoes = 10;

        String nivelDoNinja = (numeroDeMissoes >= 10)
                ? "Esse ninja está com 10 ou mais missões."
                : "Esse ninja tem menos de 10 missões.";

        System.out.println(nivelDoNinja);
    }
}
