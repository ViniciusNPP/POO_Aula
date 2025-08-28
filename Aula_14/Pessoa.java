package Aula_14;

public abstract class Pessoa {
    public Pessoa(String nome, int idade, String sexo){
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.experiencia = 0;
    }
    
    protected String nome;
    protected String sexo;
    protected int idade;
    protected int experiencia;

    protected void ganharExp(){
        this.experiencia++;
    }
}
