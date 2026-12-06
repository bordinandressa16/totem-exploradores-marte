package modelo;

import java.util.ArrayList;

public class Pessoa
{

    public String nome;
    public String dataNascimento;
    public int acertos;
    ArrayList<Totem.Resposta> respostas = new ArrayList<>();

    public String getNome()
    {
        return nome;
    }

    public String getDataNascimento()
    {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento)
    {
        this.dataNascimento = dataNascimento;
    }

    public int getAcertos()
    {
        return acertos;
    }

    public void setAcertos(int acertos)
    {
        this.acertos = acertos;
    }
}
