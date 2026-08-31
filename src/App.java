
import entidades.*;
import enums.EstadoMissao;
import enums.Raridade;
import enums.TipoItem;

public class App {
    public static void main(String[] args) throws Exception {
        Inventario inventario = new Inventario();
        Aventureiro aventureiro = new Aventureiro("Aventureiro 1", 100, inventario);

        Item itemRecompensa = new Item("Pocao", "Recupera Energia", TipoItem.POCAO, Raridade.COMUM);
        Recompensa recompensa = new Recompensa("Pocao", itemRecompensa);
        Missao missao = new Missao(
            "Missão 1", 
            EstadoMissao.NAO_INICIADA,
            50, 
            recompensa
        );

        Item itemRecompensa2 = new Item("Pocao", "Recupera Energia", TipoItem.POCAO, Raridade.COMUM);
        Recompensa recompensa2 = new Recompensa("Pocao", itemRecompensa2);
        Missao missao2 = new Missao(
            "Missão 2", 
            EstadoMissao.NAO_INICIADA,
            75, 
            recompensa2
        );

        aventureiro.realizarMissao(missao);

        aventureiro.usarPocao();
    
        aventureiro.realizarMissao(missao2);
    }
}
