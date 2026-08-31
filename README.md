# Aventura Solo

## Estrutura de Pacotes

- `com.jogo.item`: Classes `Item`, `TipoItem` e `Raridade`.
- `com.jogo.missao`: Classes `Missao` e `EstadoMissao`.
- `com.jogo.personagem`: Classes `Aventureiro` e `Inventario`.
- `com.jogo.recompensa`: Classe `Recompensa`.
- `com.jogo`: Classe principal `Main.java`.

## Estrutura de enums
 
# EstadoMissao.java
- Define os estados do ciclo de vida de uma missão no jogo.
- Valores: NAO_INICIADA, INICIADA, EM_PROGRESSO, CONCLUIDA e FALHADA.
- Aplicação: Garante o controle seguro das transições de progresso da classe Missao.

# Raridade.java
- Categoriza a preciosidade e a escala de poder dos itens.
- Valores: COMUM, INCOMUM, RARO e EPICO.
- Aplicação: Utilizado pela classe Item para classificar o nível dos equipamentos e recompensas.

# TipoItem.java
- Define as categorias funcionais dos equipamentos e artefatos.
- Valores: ARMA, ARMADURA e POCAO.
- Aplicação: Permite diferenciar consumíveis (usados para recuperar energia) de equipamentos utilizáveis pelo aventureiro.

## Estrutura de entidades

# Aventureiro.java
- Gerencia o personagem principal, seus atributos vitais, uso de consumíveis e o fluxo de execução de missões.
- Atributos: nome, energia e inventario.
- realizarMissao(Missao): Altera o estado da missão para INICIADA. Se houver energia suficiente, consome o custo, coleta a recompensa no inventário e marca como CONCLUIDA. Caso contrário, define como FALHADA.
- usarPocao(): Procura uma poção no inventário, recupera até 20 pontos de energia (limite 100) e remove o consumível utilizado.

# Inventario.java
- Gerencia a lista dinâmica de itens pertencentes ao aventureiro.
- Atributos: itens (List<Item>).
- adicionarItem(Item): Insere um novo item na coleção.
- removerItem(Item): Remove um item da coleção após o uso ou descarte.

# Item.java
- Define a estrutura dos artefatos, consumíveis e equipamentos.
- Atributos: nome, descricao, tipo (TipoItem) e raridade (Raridade).
- Encapsulamento completo com métodos getters e setters.
- Categorização via enums para determinar o comportamento do item.

# Missao.java
- Representa os desafios a serem cumpridos pelo aventureiro no jogo.
- Atributos: descricao, estado (EstadoMissao), energiaGasta e recompensa (Recompensa).
- Armazena o custo de energia necessário para sua realização e a recompensa atrelada.
- Permite a atualização dinâmica de seu progresso através do método setEstado(EstadoMissao).

# Recompensa.java
- Representa os prêmios concedidos ao concluir uma missão com sucesso.
- Atributos: descricao e item (Item).
- Classe imutável, garantindo que a recompensa definida não seja alterada após a criação.
- Vincula um item específico como prêmio concedido ao aventureiro.

## Execução do Sistema

- A mecânica do projeto gira em torno da evolução do personagem e do gerenciamento de seus recursos através do seguinte ciclo de ações:
- Criação do Personagem: O jogador inicia definindo o nome do aventureiro e sua quantidade inicial de energia.
- Execução de Missões: O aventureiro consome parte de sua energia para iniciar e enfrentar os desafios de uma missão.
- Resgate de Recompensas: Ao concluir a missão com sucesso, o aventureiro é recompensado com um novo item para seu inventário.
- Uso de Consumíveis: O item obtido pode ser utilizado estrategicamente — por exemplo, ao consumir uma Poção de Cura, o aventureiro recupera seus pontos de energia para se preparar para o próximo desafio.
