package Aula_5.Exercicio;

public class Banco {
    public static void main(String[] args) {
        /*
         Jubilei vai abrir uma conta poupança e depositar R$ 300
         Creusa vai abrir uma conta corrente e depositar R$ 500
         Creusa vai sacar R$ 100
        */
        Conta jubileu = new Conta();
        Conta creusa = new Conta();

        jubileu.abrirConta();
        creusa.fecharConta();

        jubileu.depositar(300);
        creusa.depositar(500);

        creusa.sacar(100);
        creusa.pagarMensal();
        jubileu.pagarMensal();

        jubileu.sacar(0);
        creusa.depositar(0);

        creusa.fecharConta();
        creusa.sacar(creusa.getSaldo());
        creusa.pagarMensal();
        creusa.fecharConta();
        creusa.depositar(12);
        creusa.fecharConta();
    }
}
