package Aula_12;

public class heranca_sobreposicao {
    public static void main(String[] args) {
        Mamifero m = new Mamifero();
        Reptil r = new Reptil();
        Peixe p = new Peixe();
        Ave a = new Ave();

        m.setIdade(5);
        m.setPeso(30.5f);
        m.setMembros(4);
        m.setCorPelo("Marrom");
        m.status();
        m.alimentar();
        m.emitirSom();
        m.locomover();

        r.setIdade(2);
        r.setPeso(2.1f);
        r.setMembros(2);
        r.setCorEscama("Verde");
        r.status();
        r.alimentar();
        r.emitirSom();
        r.locomover();

        p.setCorEscama("Azul");
        p.setIdade(1);
        p.setPeso(2.7f);
        p.setMembros(2);
        p.status();
        p.alimentar();
        p.emitirSom();
        p.locomover();
        p.soltarBolha();

        a.setCorPena("Branca");
        a.setIdade(5);
        a.setPeso(10);
        a.setMembros(4);
        a.status();
        a.alimentar();
        a.emitirSom();
        a.locomover();
        a.fazerNinho();
    }
}
