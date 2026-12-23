package Exercicio11ControleRemoto.model;

public class ControleRemoto implements Controlador
{
    private Integer volume;
    private Boolean ligado;
    private Boolean tocando;

    public ControleRemoto()
    {
        this.volume = 50;
        this.ligado = false;
        this.tocando = false;
    }

    private Integer getVolume()
    {
        return volume;
    }

    private Boolean getLigado()
    {
        return ligado;
    }

    private Boolean getTocando()
    {
        return tocando;
    }

    private void setVolume(Integer volume)
    {
        this.volume = volume;
    }

    private void setLigado(Boolean ligado)
    {
        this.ligado = ligado;
    }

    private void setTocando(Boolean tocando)
    {
        this.tocando = tocando;
    }

    @Override
    public void ligar()
    {
        if (getLigado() == false)
        {
            this.setLigado(true);
        }
    }

    @Override
    public void desligar()
    {
        if (getLigado() == true)
        {
            this.setLigado(false);
        }
    }

    @Override
    public void abrirMenu()
    {
        if (getLigado() == true)
        {
            System.out.println("----------MENU----------");
            System.out.println("Está ligado? " + this.getLigado());
            System.out.println("Está tocando? " + this.getTocando());
            System.out.println("Volume: " + this.getVolume());
            for (int i = 0; i < this.getVolume(); i += 10)
            {
                System.out.print("|");
            }
        }
    }

    @Override
    public void fecharMenu()
    {
        if (getLigado() == true)
        {
            System.out.println("Fechando menu");
        }
    }

    @Override
    public void maisVolume()
    {
        if (this.getLigado() == true)
        {
            this.setVolume(this.getVolume()+1);
        }
    }

    @Override
    public void menosVolume()
    {
        if (this.getLigado() == true)
        {
            this.setVolume(this.getVolume()-1);
        }
    }

    @Override
    public void ligarMudo()
    {
        if (this.getLigado() == true && this.getVolume() > 0)
        {
            this.setVolume(0);
        }
    }

    @Override
    public void desligarMudo()
    {
        if (this.getLigado() == true && this.getVolume() == 0)
        {
            this.setVolume(25);
        }
    }

    @Override
    public void play()
    {
        if (this.getLigado() == true && this.getTocando() == false)
        {
            this.setTocando(true);
        }
    }

    @Override
    public void pause()
    {
        if (this.getLigado() == true && this.getTocando() == true)
        {
            this.setTocando(false);
        }
    }
}
