
package Exercicio10Etiquetas.model;

public class ProdutoImportado extends Produto
{
    private Double taxa;

    public ProdutoImportado(String nome, Double preco, Double taxa)
    {
        super(nome, preco);
        this.taxa = taxa;
    }

    public Double getTaxa()
    {
        return taxa;
    }

    public Double precoTotal()
    {
        return getPreco() + taxa;
    }

    @Override
    public String etiqueta()
    {
        return getNome()
                + " R$ " + String.format("%.2f", precoTotal())
                + " (Taxa alfandegaria: R$ "
                + String.format("%.2f", taxa) + ")";
    }
}
