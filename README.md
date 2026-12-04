# Dragon Ball: O Limite dos Deuses

Jogo de luta 2D para desktop, feito 100% em **Java (JDK 21)** com **Swing/AWT**, inspirado no universo de *Dragon Ball*. É um projeto de portfólio, sem qualquer intenção lucrativa.

> **Nota honesta:** este é um projeto mais antigo que foi finalizado sob prazo curto. Por isso, alguns sprites e visuais têm limitações desse período. Ele ainda é uma boa demonstração prática de lógica de jogo, gerenciamento de recursos, IA básica e programação orientada a objetos em Java — e é exatamente para isso que ele serve aqui, como parte do meu portfólio.

---

## 🎮 Como jogar (sem compilar nada)

A forma mais fácil de testar o jogo é baixando o pacote já pronto para execução:

1. **Baixe o jogo** pelo link de distribuição: <https://lnkd.in/etteQWjf>
2. **Extraia o arquivo `.zip`** em qualquer pasta do seu computador.
3. **Execute o `verificar.bat`** com um duplo clique. Esse script:
   - Verifica se o **Java** está instalado na máquina;
   - Se **não estiver**, oferece duas opções no terminal:
     - **`[1]`** — instalar o Java automaticamente pela própria ferramenta do script;
     - **`[2]`** — instalar o Java manualmente (o script abre o site oficial);
   - Ao final (ou se o Java já estiver presente), **inicia o jogo**.

### ⚠️ Avisos importantes

- O **`verificar.bat`** e o **`.jar`** do jogo **precisam ficar na mesma pasta** após a extração.
- **Não renomeie o arquivo do jogo** (o `.jar`) antes de executá-lo pela primeira vez — ele precisa manter o nome original para configurar/instalar dependências corretamente na primeira execução.
- O **manual de controles / como jogar** está incluído dentro do `.zip`.

---

## 🛠️ Como rodar a partir do código-fonte (para devs)

1. Descompacte ou clone este repositório.
2. Abra a pasta do projeto no **VS Code** (ou em qualquer IDE Java compatível com **JDK 21**).
3. Compile os arquivos `.java` da pasta `src/` e execute a classe `Main` (é a classe de entrada do programa). Em IDE, isso normalmente é só clicar em "Run" com `Main.java` aberto.

Exemplo compilando via terminal (a partir da raiz do projeto):

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

> Todos os recursos (sprites, fundos, sons) são carregados via `getResource()`, então funcionam tanto a partir da pasta `src` quanto empacotados em um `.jar`.

---

## 📁 Estrutura do projeto

```
Dragon ball O limite dos deuses/
├── src/
│   ├── Main.java              # Ponto de entrada (janela fullscreen, ignora escala do Windows)
│   ├── TelaIntro.java         # Intro animada sincronizada com áudio (frame a frame)
│   ├── MenuPrincipal.java     # Menu inicial com fundo animado
│   ├── TelaJogo.java          # Loop principal do jogo, input, HUD e estados de vitória/derrota
│   ├── Goku.java              # Personagem jogável: formas, animações, ataques e especiais
│   ├── Vegeta.java            # Oponente controlado por IA: perseguição, combate e transformações
│   ├── Som.java               # Engine de áudio (WAV via javax.sound, volume, loop e sincronização)
│   ├── barraKi.png / bV.png / bVVegeta.png   # Texturas de HUD
│   ├── goku/                  # Sprites do Goku por forma (base, SSJ, Deus, Blue, Instinto, Ultra Instinto)
│   ├── vegeta/                # Sprites do Vegeta por forma (base, SSJ, Deus, Blue, Ultra Ego)
│   ├── efeitosGraficos/       # Anéis, poeira, explosões e golpes
│   ├── fundo/                 # Cenários, fundos animados e telas de fim de jogo
│   ├── intro/                 # Frames da intro
│   └── sons/                  # Efeitos sonoros e músicas (WAV)
├── bin/                       # Saída da compilação (classes)
└── build.ps1                  # Script opcional para gerar o DragonBall.jar
```

---

## ⚔️ Funcionalidades

### Personagens e transformações
- **Goku** controlado pelo jogador, com cadeia de transformações: **Base → Super Saiyajin → Deus → Blue → Instinto Incompleto → Ultra Instinto**, cada uma com sprites, ataques e especial próprios.
- **Vegeta** controlado por **IA**, também com transformações progressivas (**Base → SSJ → Deus → Blue → Ultra Ego**) conforme acumula pontos durante a luta.

### Combate
- Movimentação livre em 4 direções (setas/WASD via `TelaJogo`).
- Combos de ataque com sequências de sprites por forma.
- Especiais com carregamento de **Ki** (barra na tela): Kamehameha (Goku), Final Flash (Vegeta), com sincronização de voz + efeito sonoro + animação de energia.
- Sistema de colisão por `Rectangle` (hitboxes) para golpes, especiais e explosões.
- HUD com barras de vida e de Ki para os dois personagens.

### IA do Vegeta
- Persegue o Goku, mantém distância de ataque e decide quando atacar ou carregar Ki.
- Inicia o especial automaticamente quando o Ki está carregado.
- Transição de forma desbloqueada por pontuação acumulada na luta.

### Áudio
- Classe `Som` encapsula `javax.sound.sampled.Clip` com controle de volume, loop, posição e duração.
- Música de fundo com troca de faixa em tempo de execução e "mute" por tecla.
- Sons sincronizados com animações (ex.: a energia do Kamehameha só dispara quando a voz chega no tempo certo da faixa).

### Apresentação
- Intro animada frame a frame sincronizada com o áudio.
- Menu e telas de fim de jogo (vitória/derrota) animadas.
- Janela fullscreen que **ignora a escala do Windows** (100%, 125%, 150%…) usando pixels reais do monitor.

---

## 🧠 Habilidades demonstradas

- **Java orientado a objetos**: separação em classes de tela, personagem, áudio e loop de jogo.
- **Swing/AWT**: `JFrame`, `JPanel`, `paintComponent`, `Timer` para game loop e animações.
- **Gerenciamento de recursos**: carregamento preguiçoso e redimensionamento de imagens para controlar o uso de memória com milhares de sprites.
- **Animação sprite-based**: máquinas de estado por personagem (parado, andando, atacando, transformando, especial).
- **IA de oponente**: máquina de estados simples com decisão de ataque, fuga, carga de Ki e uso de especial.
- **Áudio programático**: controle de `Clip` com volume, sincronização e loops.
- **Colisões e hitboxes**: lógica de combate baseada em `Rectangle.intersects`.
- **Empacotamento e distribuição**: geração de `.jar` executável com recursos embutidos + script de instalação para usuários finais.

---

## 📄 Aviso de uso e direitos

Este é um **projeto acadêmico/de portfólio, sem qualquer fim lucrativo**. O universo de *Dragon Ball* é propriedade de seus respectivos detentores de direitos (Akira Toriyama, Toei Animation, Shueisha, etc.) e é aqui usado apenas como **inspiração em um fan project**. Todos os sprites, sons e demais assets foram utilizados exclusivamente para fins educacionais e de demonstração de habilidade técnica.

Se algum detentor de direitos desejar a remoção de qualquer material, basta entrar em contato.
