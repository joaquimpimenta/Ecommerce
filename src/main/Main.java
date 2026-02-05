package main;
import service.*;
import view.*;

public class Main {
    public static void main(String[] args) {
        
        int opcaoEscolhida;
        Visualizar visualizar = new Visualizar();
        OrdemServico ordemServico = new OrdemServico();

        do{

            opcaoEscolhida = visualizar.menu();

            if(opcaoEscolhida > 4){
                visualizar.Erro();
            }


            ordemServico.GerenciarMenu(opcaoEscolhida, visualizar);

        }while(opcaoEscolhida != 0);

            visualizar.SaindoDoSistema();
    }
}
