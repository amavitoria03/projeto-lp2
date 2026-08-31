package entidades;

import enums.EstadoMissao;

public class Missao {
    private String descricao;
    private EstadoMissao estado;
    private int energiaGasta;
    private Recompensa recompensa;

    public Missao(
        String descricao, 
        EstadoMissao estado, 
        int energiaGasta, 
        Recompensa recompensa
    ) {
        this.descricao = descricao;
        this.estado = estado;
        this.energiaGasta = energiaGasta;
        this.recompensa = recompensa;
    }

    public void setEstado(EstadoMissao estado) {
        this.estado = estado;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getEnergiaGasta() {
        return energiaGasta;
    }

    public Recompensa getRecompensa() {
        return recompensa;
    }
}
