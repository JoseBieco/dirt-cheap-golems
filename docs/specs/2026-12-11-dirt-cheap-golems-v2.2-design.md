# Dirt Cheap Golems 2.2: quatro golens novos

Mesmas regras dos golens existentes: pilar de 2 blocos do material + Núcleo de Golem, integridade 0–100 que só desce,
casa com raio `homeRadius`, rachaduras em 66/33 e nunca miram jogadores, golens do mod, Iron/Snow Golems ou mobs passivos.
Todo número abaixo é configurável em `dirtcheapgolems-common.toml`.

| Golem | Material (tag `materials/*`) | Papel | Fraqueza | Ao desmoronar |
|---|---|---|---|---|
| Musgo: o Jardineiro | `moss` = bloco de musgo, musgo pálido | Anda até plantações, mudas, caules e arbustos de frutas que ainda crescem e aplica farinha de osso (custo 1, a cada `bonemealInterval` = 60 ticks) | Resseca: −1/s no Nether ou em biomas sem chuva (deserto, savana, badlands) | 50% bloco de musgo |
| Pedregulho: o Provocador | `cobblestone` = pedregulho, pedregulho com musgo, pedra, andesito, diorito, granito, tufo | Tanque: a cada segundo, hostis a até `tauntRange` = 8 blocos que miram outra coisa passam a mirar o golem (custo 1 por mob provocado). Vida 40, armadura 6, nunca ataca. Ignora chefes (`#c:bosses`) | Lento (velocidade 0,15) e cada golpe corpo a corpo recebido custa 1 | 50% pedregulho |
| Gelo/Neve: o Congelador | `ice` = bloco de neve, gelo compactado, gelo azul | Aura: a cada segundo, hostis a até `auraRange` = 5 blocos ganham Lentidão II por 60 ticks (custo 1 por pulso que pegou alguém). Congela água parada sob os pés em gelo fosco (como Passos Gelados, raio 2) | Derrete: −1/s em biomas quentes (temperatura base ≥ 1,0), −3/s pegando fogo ou na lava | 50% bola de neve ×4 |
| Areia das Almas: o Vigia | `soul_sand` = areia das almas, terra das almas | Parado. A cada `watchInterval` = 40 ticks, hostis a até `watchRange` = 16 blocos ganham Brilho por 100 ticks (custo 1 por pulso que pegou alguém) | Sol: −1/s de dia sob céu aberto | 50% areia das almas |

Modelos no Blockbench (fontes em `art/`), um por golem, com os mesmos ossos dos outros. O Vigia tem camada brilhante (olhos de fogo das almas).
