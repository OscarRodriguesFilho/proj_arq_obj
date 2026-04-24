package br.insper.minispotify.aprendizado;

public abstract class Servivo_abstrato {
    public int idade;

    public abstract void respirar();
    public void dormir(){
        System.out.println("dormindo...");
    };
    public Servivo_abstrato(int idade){  // não pode ter void  se não não vira construtor
        this.idade = idade;
    }
}
