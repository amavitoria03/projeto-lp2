package entidades;

import enums.Raridade;
import enums.TipoItem;

public class Item {
    private String nome;
    private String descricao;
    private TipoItem tipo;
    private Raridade raridade;

    public Item(String nome, String descricao, TipoItem tipo, Raridade raridade) {
        this.nome = nome;
        this.descricao = descricao;
        this.tipo = tipo;
        this.raridade = raridade;
    }

    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public TipoItem getTipo() {
        return tipo;
    }
    public Raridade getRaridade() {
        return raridade;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public void setTipo(TipoItem tipo) {
        this.tipo = tipo;
    }
    public void setRaridade(Raridade raridade) {
        this.raridade = raridade;
    }
}
