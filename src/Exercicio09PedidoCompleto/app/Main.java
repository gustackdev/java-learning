
package Exercicio09PedidoCompleto.app;

import Exercicio09PedidoCompleto.model.*;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe os dados do Cliente:");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Data de Nascimento (DD/MM/AAAA): ");
        String dataNascimento = scanner.nextLine();

        Cliente cliente = new Cliente(nome, email, dataNascimento);

        System.out.println("\nInforme os dados do Pedido:");

        System.out.print("Status (0 - PENDENTE, 1 - PROCESSANDO, 2 - ENVIADO, 3 - ENTREGUE): ");
        int opcaoStatus = scanner.nextInt();

        while(opcaoStatus < 0 || opcaoStatus > 3)
        {
            System.out.print("Status invalido. Digite novamente: ");
            opcaoStatus = scanner.nextInt();
        }

        StatusPedido status = StatusPedido.values()[opcaoStatus];

        Pedido pedido = new Pedido(cliente, status);

        System.out.print("Quantos itens para este pedido? ");
        int quantidadeItens = scanner.nextInt();
        scanner.nextLine();

        for(int i = 0; i < quantidadeItens; i++)
        {
            System.out.println("\nInforme os dados do item " + (i + 1) + ":");

            System.out.print("Nome do produto: ");
            String nomeProduto = scanner.nextLine();

            System.out.print("Preco do produto: ");
            Double preco = scanner.nextDouble();

            System.out.print("Quantidade: ");
            Integer quantidade = scanner.nextInt();
            scanner.nextLine();

            Produto produto = new Produto(nomeProduto, preco);

            ItemPedido item = new ItemPedido(quantidade, preco, produto);

            pedido.adicionarItem(item);
        }

        System.out.println("\nRESUMO DO PEDIDO:");
        System.out.println(pedido);

        scanner.close();
    }
}
