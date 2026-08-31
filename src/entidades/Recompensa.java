package entidades;

public final class Recompensa {
    private final String descricao;
    private final Item item;

    public Recompensa(String descricao, Item item) {
        this.descricao = descricao;
        this.item = item;
    }

    public String getDescricao() {
        return descricao;
    }

    public Item getItem() {
        return item;
    }
}
