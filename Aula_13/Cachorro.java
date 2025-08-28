package Aula_13;

public class Cachorro extends Lobo{
    public Cachorro(int idade, float peso, int membros){
        this.idade = idade;
        this.peso = peso;
        this.membros = membros;
    }
    
    @Override
    public void emitirSom(){
        System.out.println("Au au au!");
    }

    public void reagir(String frase){
        if(frase == "agradavel"){
            System.out.println("Abanou e latiu para vc");
        }
        else{
            System.out.println("Ronou para vc");
        }
    }
    public void reagir(int hora, int min){
        if(hora < 12){
            System.out.println("Ele abana o rabo para vc");
        }
        else if(hora < 18){
            System.out.println("Ele abana o rabo e late para vc");
        }
        else {
            System.out.println("Ele te ignora...");
        }
    }
    public void reagir(boolean dono){
        if(dono){
            System.out.println("Ele abana em sinal de alegria");
        }
        else{
            System.out.println("ele rosna com desconfiança");
        }
    }
    public void reagir(){
        if (this.idade < 5){
            if(this.peso < 10){
                System.out.println("Ele abana alegremente para vc");
            }
            else {
                System.out.println("Ele late pra vc querendo comida");
            }
        }
        else{
            if (this.peso < 10){
                System.out.println("Ele rosna para vc, tentando chamar sua atenção");
            }
            else {
                System.out.println("ele continua dormindo...");
            }
        }
    }
}
