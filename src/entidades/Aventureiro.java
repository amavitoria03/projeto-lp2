package entidades;

import enums.EstadoMissao;

public class Aventureiro {
    private String nome;
    private int energia;
    private Inventario inventario;

    public Aventureiro(String nome, int energia, Inventario inventario) {
        this.nome = nome;
        this.energia = energia;
        this.inventario = inventario;
    }

    public void realizarMissao(Missao missao) {
        missao.setEstado(EstadoMissao.INICIADA);
        System.out.println("Aventureiro " + nome + " está realizando a missão: " + missao.getDescricao());

        if (energia < missao.getEnergiaGasta()) {
            missao.setEstado(EstadoMissao.FALHADA);
            System.out.println("Energia insuficiente para realizar a missão: " + missao.getDescricao());
            System.out.println("Missão " + missao.getDescricao() + " falhou.");
            return;
        }
         
        energia -= missao.getEnergiaGasta();

        Recompensa recompensa = missao.getRecompensa();
        Item itemRecompensa = recompensa.getItem();
        inventario.adicionarItem(itemRecompensa);

        missao.setEstado(EstadoMissao.CONCLUIDA);
        System.out.println("Missão " + missao.getDescricao() + " concluída com sucesso!");
    }

    public void usarPocao() {
        if (energia < 100) {
            for (Item item : inventario.getItens()) {
                if (item.getTipo() == enums.TipoItem.POCAO) {
                    energia += 20;
                    if (energia > 100) {
                        energia = 100;
                    }
                    inventario.removerItem(item);
                    System.out.println("Poção usada! Energia atual: " + energia);
                    break;
                }
            }
        } else {
            System.out.println("Energia já está no máximo. Não é necessário usar poção.");
        }
    } 

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }
}

