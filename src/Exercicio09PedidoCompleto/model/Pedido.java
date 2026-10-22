
package Exercicio09PedidoCompleto.model;

import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Pedido
{
    private Date momento;
    private StatusPedido status;
    private Cliente cliente;
    private ArrayList<ItemPedido> itens;

    public Pedido(Cliente cliente, StatusPedido status)
    {
        this.momento = new Date();
        this.cliente = cliente;
        this.status = status;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemPedido item)
    {
        itens.add(item);
    }

    public void removerItem(ItemPedido item)
    {
        itens.remove(item);
    }

    public Double total()
    {
        Double total = 0.0;

        for(ItemPedido item : itens)
        {
            total += item.subtotal();
        }

        return total;
    }

    public String toString()
    {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        String resumo = "Momento do pedido: " + formato.format(momento)
                + "\nStatus do pedido: " + status
                + "\nCliente: " + cliente
                + "\n\nItens do Pedido:\n";

        for(ItemPedido item : itens)
        {
            resumo += item.toString() + "\n";
        }

        resumo += "Valor Total: R$ " + String.format("%.2f", total());

        return resumo;
    }
}
