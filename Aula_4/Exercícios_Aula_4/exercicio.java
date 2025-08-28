package Aula_4.Exercícios_Aula_4;

public class exercicio {
    public static void main(String[] args){
        Mesa mesa = new Mesa();
        mesa.cor = "Marrom";
        mesa.material = "Madeira";
        mesa.altura = 1.2f;
        mesa.largura = 2.3f;
        mesa.comprimento = 1.2f;
        mesa.gavetas = 3;

        mesa.abrir_gaveta();
        mesa.fechar_gaveta();

        Garrafa garrafa = new Garrafa();
        garrafa.cor = "Azul";
        garrafa.material = "Metal";
        garrafa.liquido = "Água";
        garrafa.cheia = true;

        garrafa.abrir();
        garrafa.beber();
        garrafa.beber();
        garrafa.fechar();
        garrafa.beber();
    }
}
