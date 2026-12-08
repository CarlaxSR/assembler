# Assembler — Montador Hack

Montador (Assembler) que traduz programas em Assembly Hack (`.asm`) para código de máquina binário de 16 bits (`.hack`), executável no CPU Emulator do Nand2Tetris (Project 06).

## Integrantes da Dupla
- Carla Sofia Santos Ribeiro - Matrícula: 20260001259
- Marcos Davi Taveira de Sousa - Matrícula: 20260001197

## 🎥 Vídeo de Apresentação
- [Assistir à Apresentação Completa](https://drive.google.com/file/d/1hH2STverJFTi-Sk-Efo6jJNxIUqEMHoM/view?usp=sharing)

## Linguagem e Versão
- **Java (JDK 17+)** — escolhida pela continuidade com os projetos anteriores da disciplina, tipagem estática forte (`enum`, `Map`) e facilidade de modularização por pacotes.

## Estrutura do Projeto
- `src/parser/` — limpeza de comentários/espaços e decomposição de instruções A, C e L.
- `src/code/` — tabelas binárias puras para `dest`, `comp` e `jump` (com suporte a `DM` e `ADM`).
- `src/symbol_table/` — tabela de símbolos com pré-definições Hack (`R0`–`R15`, `SP`–`THAT`, `SCREEN`, `KBD`).
- `src/main/` — tradutor em duas passagens (rótulos na 1ª, geração binária e variáveis a partir de 16 na 2ª).
- `src/test/` — testes unitários para `Code` e `SymbolTable`.

## Como Compilar e Executar

### 1. Compilar
```bash
javac -d out src/parser/*.java src/code/*.java src/symbol_table/*.java src/main/*.java src/test/*.java
```

### 2. Montar um arquivo `.asm`
```bash
java -cp out main.Main projects/6/max/Max.asm
```
*(Gera `projects/6/max/Max.hack` no mesmo diretório).*

### 3. Rodar os testes unitários
```bash
java -cp out test.AssemblerTest
```

## Resultado dos Testes

| Programa | Etapa | Validação (`diff` vs. Referência) | Execução no CPU Emulator |
| --- | --- | --- | --- |
| `Add.asm` | Etapa 1 | Idêntico (0 diferenças) | `RAM[0] = 5` |
| `MaxL.asm` | Etapa 1 | Idêntico (0 diferenças) | Maior valor em `RAM[2]` |
| `RectL.asm` | Etapa 1 | Idêntico (0 diferenças) | Retângulo desenhado na tela |
| `PongL.asm` | Etapa 1 | Idêntico (0 diferenças) | Jogo executando normalmente |
| `Max.asm` | Etapa 2 | Idêntico a `MaxL.hack` | Maior valor em `RAM[2]` |
| `Rect.asm` | Etapa 2 | Idêntico a `RectL.hack` | Retângulo desenhado na tela |
| `Pong.asm` | Etapa 2 | Idêntico a `PongL.hack` | Jogo executando normalmente |
