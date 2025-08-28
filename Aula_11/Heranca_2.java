package Aula_11;

public class Heranca_2 {
    public static void main(String[] args) {
        //Pessoa p1 = new Pessoa();
        Aluno p1 = new Aluno();
        Bolsista p2 = new Bolsista();

        p1.setNome("Andre");
        p1.pagarMensalidade();

        p2.setNome("Luana");
        p2.pagarMensalidade();
        p2.renovarBolsa();
    }
}
