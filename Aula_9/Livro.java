package Aula_9;

public class Livro implements Interface {
    private String titulo;
    private String autor;
    private int totalPag;
    private int pagAtual;
    private boolean aberto;
    private Leitor leitor;

    public Livro(String titulo, String autor, int totalPag, Leitor leitor) {
        setTitulo(titulo);
        setAutor(autor);
        setTotalPag(totalPag);
        setPagAtual(0);
        setAberto(false);
        setLeitor(leitor);
    }

    public void detalhes() {
        System.out.println("Eu, " + this.leitor.getNome());
        System.out.println("O livro se chama " + getTitulo());
        System.out.println("Foi escrito por " + getAutor());
        System.out.println("Tem " + getTotalPag() + " páginas");
        if (isAberto()) {
            if (getPagAtual() > 0){
                System.out.println("Eu li até a página " + getPagAtual());
            }
            else {
                System.out.println("Apenas abri o livro, mas ainda não li nada");
            }
        }
        else {
            System.out.println("Nem abri o livro ainda");
        }
        System.out.println("==============================================");
    }

    @Override
    public void abrir() {
        System.out.println("Abri o livro " + getTitulo());
        setAberto(true);
        System.out.println("==============================================");
    }

    @Override
    public void fechar() {
        System.out.println("Fechei o livro " + getTitulo());
        setAberto(false);
        System.out.println("==============================================");
    }

    @Override
    public void folhear(int p) {
        if (isAberto()) {     
            if (p > getTotalPag()){
                System.out.println("O livro só tem " + getTotalPag());
            }
            else {
                System.out.println("Pronto, folheei "+ p+" páginas");
            }
        }
        else {
            System.out.println("Eu tenho que abrir o livro primeiro");
        }
        System.out.println("==============================================");
    }

    @Override
    public void avancarPag() {
        if (isAberto()) {
            if (getPagAtual() + 1 > getTotalPag()){
                System.out.println("Eu já terminei de ler o livro, não tem mais oq eu ler");
            }
            else if(getPagAtual() + 1 == getTotalPag()) {
                setPagAtual(getPagAtual() + 1);
                System.out.println("Acabei de ler o livro, demorou mas valeu a pena");
            }
            else {
                setPagAtual(getPagAtual() + 1);
                System.out.println("Agora estou na página "+ getPagAtual());
            }
        }
        else {
            System.out.println("Eu tenho que abrir o livro primeiro");
        }
        System.out.println("==============================================");
    }

    @Override
    public void voltarPag() {
        if (isAberto()) {
            if (getPagAtual() - 1 <= 0){
                System.out.println("Eu já estou na primeira página do livro");
            }
            else {
                setPagAtual(getPagAtual() - 1);
                System.out.println("Voltei para a página "+ getPagAtual());
            }
        }
        else {
            System.out.println("Eu tenho que abrir o livro primeiro");
        }
        System.out.println("==============================================");
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getTotalPag() {
        return totalPag;
    }
    public void setTotalPag(int totalPag) {
        this.totalPag = totalPag;
    }
    public int getPagAtual() {
        return pagAtual;
    }
    public void setPagAtual(int pagAtual) {
        this.pagAtual = pagAtual;
    }
    public boolean isAberto() {
        return aberto;
    }
    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }
    public Leitor getLeitor() {
        return leitor;
    }
    public void setLeitor(Leitor leitor) {
        this.leitor = leitor;
    }

    
}
