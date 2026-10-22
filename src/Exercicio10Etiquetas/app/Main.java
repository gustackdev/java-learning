
package Exercicio10Etiquetas.app;

import Exercicio10Etiquetas.model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Produto> produtos = new ArrayList<>();

        System.out.print("Digite o numero de produtos: ");
        int quantidadeProdutos = scanner.nextInt();
        scanner.nextLine();

        for(int i = 0; i < quantidadeProdutos; i++)
        {
            System.out.println("\nDados do produto #" + (i + 1) + ":");

            System.out.print("Comum, usado ou importado (c/u/i)? ");
            char tipo = scanner.next().charAt(0);
            scanner.nextLine();

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Preco: ");
            Double preco = scanner.nextDouble();
            scanner.nextLine();

            if(tipo == 'i')
            {
                System.out.print("Taxa alfandegaria: ");
                Double taxa = scanner.nextDouble();
                scanner.nextLine();

                Produto produto = new ProdutoImportado(nome, preco, taxa);
                produtos.add(produto);
            }
            else if(tipo == 'u')
            {
                System.out.print("Data de fabricacao (DD/MM/AAAA): ");
                String dataFabricacao = scanner.nextLine();

                Produto produto = new ProdutoUsado(nome, preco, dataFabricacao);
                produtos.add(produto);
            }
            else
            {
                Produto produto = new Produto(nome, preco);
                produtos.add(produto);
            }
        }

        System.out.println("\nETIQUETAS DE PRECO:");

        for(Produto produto : produtos)
        {
            System.out.println(produto.etiqueta());
        }

        scanner.close();
    }
}
