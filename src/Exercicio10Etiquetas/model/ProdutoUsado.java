
package Exercicio10Etiquetas.model;

public class ProdutoUsado extends Produto
{
    private String dataFabricacao;

    public ProdutoUsado(String nome, Double preco, String dataFabricacao)
    {
        super(nome, preco);
        this.dataFabricacao = dataFabricacao;
    }

    public String getDataFabricacao()
    {
        return dataFabricacao;
    }

    @Override
    public String etiqueta()
    {
        return getNome()
                + " (usado) R$ " + String.format("%.2f", getPreco())
                + " (Data de fabricacao: " + dataFabricacao + ")";
    }
}
