package model;

public class Pedidos{

    private int quantidade;
    
    public Pedidos(int quantidade){
        this.quantidade = quantidade;
    }


    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

}