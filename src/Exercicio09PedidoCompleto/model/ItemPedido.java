
package Exercicio09PedidoCompleto.model;

public class ItemPedido
{
    private Integer quantidade;
    private Double preco;
    private Produto produto;

    public ItemPedido(Integer quantidade, Double preco, Produto produto)
    {
        this.quantidade = quantidade;
        this.preco = preco;
        this.produto = produto;
    }

    public Integer getQuantidade()
    {
        return quantidade;
    }

    public Double getPreco()
    {
        return preco;
    }

    public Produto getProduto()
    {
        return produto;
    }

    public Double subtotal()
    {
        return preco * quantidade;
    }

    public String toString()
    {
        return produto.getNome()
                + ", R$ " + String.format("%.2f", preco)
                + ", Quantidade: " + quantidade
                + ", Subtotal: R$ " + String.format("%.2f", subtotal());
    }
}
