package service;
import java.util.ArrayList;
import java.util.List;
import view.Visualizar;

public class OrdemServico {
    
    List<String> listUsuario;

    public OrdemServico(){
        listUsuario = new ArrayList<>();
    }

    public void GerenciarMenu(int opcao, Visualizar visualizar){

        switch(opcao){
            case 1 :
                visualizar.UsuarioProdutoDisponivel();
                break;
            case 2:
                String produto = visualizar.UsuarioAdiconarProduto();
                
                listUsuario.add(produto);
                break;
            case 3:

            for(String u : listUsuario){
                System.out.println(u);
            }

            break;

            case 4:

            boolean removido = false;
            String pedido = visualizar.UsuarioRemoverProduto();
            
        }
    }
}
