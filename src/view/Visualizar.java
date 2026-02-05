package view;

import java.util.Scanner;

public class Visualizar {
    Scanner scanner = new Scanner(System.in);

    public int menu(){
        System.out.println("=========MENU=========");
        System.out.println("1. Produtos disponiveis");
        System.out.println("2. Adicionar produto");
        System.out.println("3. Verificar carrinho");
        System.out.println("4. Remover produto");
        System.out.println("0. Sair");
        System.out.println("Digite uma opção");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    public void Erro(){
        System.out.println("Digite uma opção valida!");
    }

    public void SaindoDoSistema(){
        System.out.println("Saindo do sistema...");
    }

    public String UsuarioProdutoDisponivel(){
        System.out.println("===PRODUTOS DISPONIVEIS===");
        System.out.println(" 1. Tenis\n 2. playstation\n 3. placa-mãe\n 4. cabo de rede\n 5. notebook dell\n 6. 32 gbs memoria ram");
        System.out.println("Pressione ENTER para prosseguir");
        return scanner.nextLine();
    }

    public String UsuarioAdiconarProduto(){
        System.out.print("Qual produto deseja adicionar no carrinho: ");
        return scanner.nextLine();
    }

    public void ItensCarrinho(){
        System.out.println("=====CARRINHO====");
    }

    public String UsuarioRemoverProduto(){
        System.out.print("Qual produto que deseja remover: ");
        return scanner.nextLine();
    }
}
