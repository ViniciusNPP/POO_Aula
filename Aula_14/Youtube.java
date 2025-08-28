package Aula_14;

public class Youtube{
    public static void main(String[] args) {
        Gafanhoto g[] = new Gafanhoto[3];
        Video v[] = new Video[3];
        Vizualizacao vi[] = new Vizualizacao[3];

        g[0] = new Gafanhoto("Pedro", 15, "M", "Pedrinho123");
        g[1] = new Gafanhoto("Roberto", 34, "M", "DestruidorFofo");
        g[2] = new Gafanhoto("Helena", 20, "F", "Kitty");

        v[0] = new Video("Como conseguir diamantes infinitos no minecraft 1.20.1!!!");
        v[0].like();
        v[1] = new Video("Você sabia que usamos apenas 2% do nosso cérebro??");
        v[1].like();
        v[1].like();
        v[1].like();
        v[1].like();
        v[1].like();
        v[1].like();
        v[2] = new Video("Comprei a nova boneca da hello kitty! Ela fala?");
        for(int i = 0; i <= 99; i++){
            v[2].like();
        }

        vi[0] = new Vizualizacao(g[0], v[0]);
        vi[0].avaliar();
        vi[1] = new Vizualizacao(g[1], v[0]);
        vi[1].avaliar(5);
        vi[2] = new Vizualizacao(g[2], v[2]);
        vi[2].avaliar(70f);

        System.out.println(g[0].toString());
        System.out.println(v[0].toString());
        System.out.println(v[2].toString());
    }
}
