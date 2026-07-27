package fundamentos.TiposDeDados;

public class DadosNaoPrimitivos {
    public static void main(String[] args) { // atalho psvm
       /*
       tudo que for digitado aqui dentro vai ser compilado pelo java
       dados não primitivos são tipos de dados em que pode-se colocar métodos para fazer alterações na variável

       dados não primitivos: String, Array, Class
       objetivo: criar um ninja e atribuir métodos a ele
        */

        String name = "Naruto";
        String nameToUpperCase = name.toUpperCase();
        System.out.println(nameToUpperCase);

        String village = "ALDEIA DA FOLHA";
        String villageToLowerCasa = village.toLowerCase();
        System.out.println(villageToLowerCasa);
    }
}
