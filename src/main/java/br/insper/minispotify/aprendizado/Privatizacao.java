package br.insper.minispotify.aprendizado;

public class Privatizacao {
    public static void main(String[] args) {
    };
    public void Para_package(){
        System.out.println("Proteção baixa");
    }
    protected void Para_classes(){
        System.out.println("Proteção máxima");
    }
    private void Para_apenas_mae(){
        System.out.println("Proteção alta");
    };
};

