package Aula_6;

public class ControleRemoto implements Controlador {
    private int volume;
    private boolean ligado;
    private boolean tocando;
    private String canais[] = {"2.10", "4.5", "8.1", "10.2", "12.7"};
    private int canalAtual = 0;

    private int getVolume() {
        return volume;
    }

    private void setVolume(int volume) {
        this.volume = volume;
    }

    private boolean isLigado() {
        return ligado;
    }

    private void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    private boolean isTocando() {
        return tocando;
    }

    private void setTocando(boolean tocando) {   
        this.tocando = tocando;
    }

    public ControleRemoto() {
        this.volume = 50;
        this.ligado = true;
        this.tocando = false;
    }

    @Override
    public void ligar() {
        if (!isLigado()) {
            setLigado(true);

            System.out.println("Controle remoto ligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Já está ligado");
        }
    }

    @Override
    public void desligar() {
        if (isLigado()) {
            setLigado(false);

            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Já está desligado");
        }
    }

    @Override
    public void abrirMenu() {
        System.out.println("Ligado: " + isLigado());
        System.out.println("Reproduzindo: " + isTocando());
        System.out.println("Canal atual: " + canais[canalAtual]);
        volume();
    }

    @Override
    public void fecharMenu() {
        System.out.println("Menu fechado...");
    }

    @Override
    public void maisVolume() {
        if (isLigado()) {
            if (getVolume() + 5 >= 100) {
                setVolume(100);

                volume();
            }
            else {
                setVolume(getVolume() + 5);

                volume();
            }
        }
    }

    @Override
    public void menosVolume() {
        if(isLigado() && getVolume() > 0) {
            setVolume(getVolume() - 5);

            volume();
        } else if(!isLigado()) {
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Volume já está no mínimo");
            System.out.println("========================================================");
        }
    }

    @Override
    public void ligarMudo() {
        if (isLigado() && getVolume() > 0) {
            setVolume(0);

            System.out.println("Volume mudo");
            System.out.println("========================================================");
        } else if(!isLigado()) {
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Já está mudo");
            System.out.println("========================================================");
        }
    }

    @Override
    public void desligarMudo() {
        if(isLigado() && getVolume() == 0) {
            setVolume(50);

            volume();
        } else if (!isLigado()) {
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Já não está mudo");
            System.out.println("========================================================");
        }
    }

    @Override
    public void play() {
        if (isLigado() && !isTocando()) {
            setTocando(true);

            System.out.println("Reproduzindo");
        } else if(!isLigado()) {
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Já está tocando");
            System.out.println("========================================================");
        }
    }

    @Override
    public void pause() {
        if (isLigado() && isTocando()) {
            setTocando(false);

            System.out.println("Pausado");
        } else if(!isLigado()) {
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Já está pausado");
            System.out.println("========================================================");
        }
    }

    public void volume() {
        System.out.print("Volume: ");

        for (int i = 0; i <= this.getVolume(); i+=10) {
            System.out.print("|");
        }
        System.out.println(" " + this.getVolume() + "%");
        System.out.println("========================================================");
    }

    @Override
    public void mudarCanalCima() {
        if (isLigado() && canalAtual < canais.length - 1) {
            canalAtual++;
            System.out.println("Canal: " + canais[canalAtual]);
        } else if (!isLigado()){
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Canal atual fora do ar");
            System.out.println("========================================================");
        }
    }

    @Override
    public void mudarCanalBaixo() {
        if (isLigado() && canalAtual > 0) {
            canalAtual--;
            System.out.println("Canal: " + canais[canalAtual]);
        } else if(!isLigado()) {
            System.out.println("Controle remoto desligado");
            System.out.println("========================================================");
        } else {
            System.out.println("Canal atual fora do ar");
            System.out.println("========================================================");
        }
    }
}
