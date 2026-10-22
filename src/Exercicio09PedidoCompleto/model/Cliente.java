
package Exercicio09PedidoCompleto.model;

public class Cliente
{
    private String nome;
    private String email;
    private String dataNascimento;

    public Cliente(String nome, String email, String dataNascimento)
    {
        this.nome = nome;
        this.email = email;
        this.dataNascimento = dataNascimento;
    }

    public String getNome()
    {
        return nome;
    }

    public String getEmail()
    {
        return email;
    }

    public String getDataNascimento()
    {
        return dataNascimento;
    }

    public String toString()
    {
        return nome + " (" + dataNascimento + ") - " + email;
    }
}
