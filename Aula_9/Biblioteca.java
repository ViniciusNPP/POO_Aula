package Aula_9;

public class Biblioteca {
    public static void main(String[] args) {
        Leitor roberto = new Leitor("roberto", 20, "masculino");
        Livro conto_de_fadas = new Livro("Peter Pan", "Van Gogh", 100, roberto);
        
        conto_de_fadas.abrir();
        conto_de_fadas.avancarPag();
        conto_de_fadas.detalhes();
        conto_de_fadas.folhear(10);

        conto_de_fadas.fechar();
        conto_de_fadas.folhear(20);

        roberto.FazerAniversario();
    }
}
