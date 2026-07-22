// anatomia e escopo

// em resumo, escopo é a acessibilidade de objetos, variáveis e funções em diferentes partes

     class Conta {
    // campo da classe: visivel em todos os metodos
     double saldo=10.0;

        public void sacar(Double valor) {
            // variavel local: so existe dentro deste metodo
            double novoSaldo = saldo - valor;
            System.out.println("Saldo apos sacar: " + novoSaldo);
        }
        public void imprimirSaldo() {
            // enxerga saldo porque e campo da classe
            System.out.println(saldo);
        }

        public static void main(String[] args) {
            Conta minhaConta = new Conta(); // cria uma conta
            minhaConta.imprimirSaldo(); // mostra o saldo
            minhaConta.sacar(3.0); // saca 3
            minhaConta.imprimirSaldo(); // mostra o saldo novo
        }
}
