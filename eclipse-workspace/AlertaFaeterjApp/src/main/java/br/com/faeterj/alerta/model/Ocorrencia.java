package br.com.faeterj.alerta.model;

import java.sql.Timestamp;

public class Ocorrencia {

    private int id;
    private String tipo;
    private String descricao;
    private String localizacao;
    private Timestamp dataHora;

    public Ocorrencia() {}

    public Ocorrencia(String tipo, String descricao, String localizacao) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.localizacao = localizacao;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public Timestamp getDataHora() { return dataHora; }
    public void setDataHora(Timestamp dataHora) { this.dataHora = dataHora; }
}