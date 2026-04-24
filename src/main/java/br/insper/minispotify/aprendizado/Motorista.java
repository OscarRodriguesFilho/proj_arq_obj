package br.insper.minispotify.aprendizado; //pertence a isso

public class Motorista {
    public static void main(String[] args){
        Carro meucarro = new Carro("BMW", "Turbo");
        meucarro.ligar();
    }
}

class Carro{
    private String marca;
    private String modelo;
    public Carro(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
        System.out.println("Carro criado com sucesso!");
    }
    public String getMarca(){
        return marca;
    }
    public String getModelo(){
        return modelo;
    }
    public void ligar(){
        System.out.println("Vrummmmm");
    }
}
