package br.insper.minispotify.aprendizado;

public class Humano extends Servivo_abstrato {
    public Humano() {
        super(42); //precisa ser a primeira linha
        System.out.println("Humano criado com sucesso!");
        System.out.println(this.idade);

    }
    @Override
    public void respirar() {
        System.out.println("Humano respirando");
    }
}

