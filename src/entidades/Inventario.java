package entidades;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private final List<Item> itens;

    public Inventario() {
        this.itens = new ArrayList<>();
    }
    public Inventario(List<Item> itens) {
        this.itens = List.copyOf(itens);
    }

    public List<Item> getItens() {
        return itens;
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public void removerItem(Item item) {
        itens.remove(item);
    }
}
