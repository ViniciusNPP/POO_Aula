package Aula_7;

public class Luta {
    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;

    public void marcarLuta(Lutador l1, Lutador l2){
        if (l1.getNome() == l2. getNome()){
            System.out.println("O lutador não pode lutar com ele mesmo");
            this.aprovada = false;
        }
        
        else if(l1.getCategoria() != l2.getCategoria()){
            System.out.println("Categorias diferentes");
            this.aprovada = false;
        }

        else {
            System.out.println("Luta aprovada!");
            aprovada = true;
            this.desafiado = l1;
            this.desafiante = l2;
        }
    }

    public void lutar(){
        if (aprovada){
            System.out.println("Do nosso lado direito ");
            desafiado.apresentar();
            System.out.println("Do lado esquerdo ");
            desafiante.apresentar();

            int vitoriasL1 = (int)(Math.random()*3)+1;
            int vitoriasL2 = (int)(Math.random()*3)+1;

            int vitorioso = vitoriasL1 - vitoriasL2;
            if (vitorioso > 0){
                System.out.println("O nosso vencedor é "+ desafiado.getNome().toUpperCase() + "!!!");
                desafiado.ganharLuta();
                desafiante.perderLuta();
            }

            else if(vitorioso < 0){
                System.out.println("O nosso vencedor é "+ desafiante.getNome().toUpperCase() + "!!!");
                desafiante.ganharLuta();
                desafiado.perderLuta();
            }
            else{
                System.out.println("A luta terminou em empate!!!");
                desafiado.empatarLuta();
                desafiante.empatarLuta();
            }
            
        }
        else {
            System.out.println("Luta não aprovada");
        }
    }
    
    public int getRounds() {
        return rounds;
    }

    public void setRounds() {
        this.rounds = (int)(Math.random()*5) + 1;
    }

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }
}
