<img width="1553" height="3101" alt="lp2_segunda_parte_UML" src="https://github.com/user-attachments/assets/81099c64-af7f-4083-a53c-f52a6e4e01c3" />


# 🎨 Componente de Criatividade

## Novo Abismo: Race Condition (ID 10)

### 📖 Descrição
O **Race Condition** é um abismo que simula um dos problemas mais complexos e imprevisíveis da programação concorrente: as condições de corrida (race conditions). Este tipo de bug ocorre quando múltiplas threads ou processos acedem a recursos partilhados sem sincronização adequada, resultando em comportamentos não determinísticos.

### 🎯 Comportamento
Quando um jogador cai no abismo **Race Condition**, o efeito é **aleatório** (tal como acontece com race conditions reais, onde o resultado depende do timing de execução):

- **50% de probabilidade**: Recua 4 casas (simulando um erro grave de sincronização)
- **30% de probabilidade**: Fica preso por 1 turno (simulando um deadlock temporário)
- **20% de probabilidade**: **Troca de posição** com outro jogador aleatório (simulando corrupção de dados partilhados)

### 💡 Razão da Escolha
Escolhemos criar o **Race Condition** porque:

1. **Relevância Atual**: Com o crescimento da programação paralela e concorrente (multicore, cloud computing, microsserviços), race conditions são um dos bugs mais difíceis de detetar e corrigir na indústria.

2. **Comportamento Único**: Ao contrário de todos os outros abismos que têm efeitos determinísticos, o Race Condition tem **comportamento aleatório**, refletindo a natureza imprevisível deste tipo de bug no mundo real.

3. **Inovação Mecânica**: A possibilidade de **trocar de posição com outro jogador** é uma mecânica completamente nova que adiciona uma camada estratégica interessante ao jogo.

4. **Ligação Temática**: Faz sentido no contexto do jogo - programadores em início de carreira frequentemente encontram race conditions quando começam a trabalhar com threading e concorrência.

---

## Nova Ferramenta: Debugger (ID 6)

### 📖 Descrição
O **Debugger** é uma ferramenta essencial no arsenal de qualquer programador. Representa os debuggers modernos (como GDB, IntelliJ Debugger, Visual Studio Debugger) que permitem inspecionar o estado do programa durante a execução, colocar breakpoints e identificar problemas complexos.

### 🎯 Comportamento
O **Debugger** protege contra o abismo **Race Condition** (ID 10). Quando um jogador possui esta ferramenta e cai numa Race Condition, a ferramenta é consumida mas o jogador **não sofre qualquer efeito negativo**.

### 💡 Razão da Escolha
Escolhemos criar o **Debugger** porque:

1. **Solução Realista**: Na vida real, debuggers são fundamentais para identificar e resolver race conditions. É a ferramenta correta para o problema correto.

2. **Relação Perfeita**: Existe uma ligação temática forte e lógica entre Race Condition (problema) e Debugger (solução). Um debugger com capacidades de análise de threading é precisamente o que se usa para detetar race conditions.

3. **Universalidade**: Todos os programadores usam debuggers, independentemente da linguagem. É uma ferramenta universal e reconhecível.

4. **Complementaridade**: Enquanto outras ferramentas protegem contra erros sintáticos ou lógicos simples, o Debugger protege contra problemas de concorrência - uma categoria completamente diferente.

---

## 🔗 Relação entre Abismo e Ferramenta

A escolha de criar **Race Condition + Debugger** como par não foi aleatória:

- **Problema Real**: Race conditions são consideradas alguns dos bugs mais difíceis de encontrar e corrigir na programação moderna
- **Solução Real**: Debuggers especializados (com suporte para threading, breakpoints condicionais, inspeção de locks) são a principal ferramenta para os resolver
- **Equilíbrio no Jogo**: A raridade e imprevisibilidade do Race Condition torna o Debugger uma ferramenta valiosa sem ser demasiado poderosa (overpowered)

Esta combinação adiciona profundidade estratégica ao jogo e ensina aos jogadores conceitos importantes de programação concorrente!

---

## 🎮 Demonstração
https://youtu.be/CrfZj7VZ4-Q
      
---

## 📊 Ícones

- **Race Condition**: `race-condition.png` - Ícone representando múltiplas threads em conflito (50x50 pixels)
- **Debugger**: `debugger.png` - Ícone representando uma ferramenta de debugging moderna (50x50 pixels)

Ambos os ícones foram criados especificamente para este projeto, com cores vibrantes e design que os torna facilmente reconhecíveis no tabuleiro de jogo.

---

## ✅ Testes Unitários

Foram criados 17 testes unitários adicionais em `TestGameManager.java` que validam:

✅ Comportamento básico do Race Condition (nome, imagem, ID)  
✅ Efeitos aleatórios do Race Condition  
✅ Garantia que não recua abaixo da posição 1  
✅ Comportamento com múltiplos jogadores  
✅ Comportamento básico do Debugger (nome, imagem, ID)  
✅ Proteção contra Race Condition  
✅ Jogador a apanhar e usar o Debugger  
✅ Integração com GameManager  
✅ Cenário completo: apanhar Debugger e usar contra Race Condition  
✅ Validação de IDs na criação de elementos  
✅ Configuração customizeBoard()  
✅ Criação de Race Condition e Debugger juntos no tabuleiro

**Cobertura de testes: 100% do código criativo**

Os testes garantem que:
- O Race Condition produz sempre resultados válidos (posição ≥ 1)
- O Debugger protege corretamente contra o Race Condition
- Ambos os elementos integram perfeitamente com o resto do jogo
- Não existem bugs ou comportamentos inesperados

---

## 🎨 Design e Implementação

### Detalhes Técnicos

**RaceConditionAbyss.java:**
- Herda de `Abyss`
- Usa `Random` para gerar comportamento não-determinístico
- Implementa três efeitos diferentes baseados em probabilidades
- Garante que a posição nunca fica abaixo de 1
- Trata corretamente o caso de jogador sozinho no tabuleiro

**DebuggerTool.java:**
- Herda de `Tool`
- Implementa `protectsAgainst(int abyssId)` retornando true apenas para ID 10
- Design minimalista e focado
- Segue o mesmo padrão das outras ferramentas do jogo

### Alterações no GameManager

Foram feitas as seguintes alterações no `GameManager.java`:

1. **criarElemento()**: Adicionados casos para ID 10 (Race Condition) e ID 6 (Debugger)
2. **validarAbismosEFerramentas()**: Limites atualizados para aceitar IDs até 10 (abismos) e 6 (ferramentas)
3. **customizeBoard()**: Configurado para ativar tanto `hasNewAbyss` como `hasNewTool`
4. **getToolIdByName()**: Adicionado mapeamento para "Debugger" → 6

**Autores:** a22405201 - Gonçalo Gonçalves | a22405291 - Lourenço Madeira
