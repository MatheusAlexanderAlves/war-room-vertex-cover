# War Room - Vertex Cover

Projeto desenvolvido para a disciplina de Estruturas de Dados II.

---

# Exercício Prático

## Simulação de War Room com Grafos

Uma empresa de infraestrutura crítica sofreu um ataque cibernético que comprometeu parte de sua rede de comunicação. O setor de resposta a incidentes montou um War Room para analisar rapidamente a situação e tomar decisões estratégicas.

A rede da empresa pode ser representada por um grafo, no qual:

- cada vértice representa um servidor, roteador ou estação;
- cada aresta representa uma conexão entre dispositivos;
- os pesos podem representar custo, latência, risco ou tempo de recuperação.

Durante a análise, a equipe percebeu que alguns dispositivos críticos precisam ser monitorados simultaneamente, porém há limitação de recursos humanos e computacionais.

O desafio do War Room é resolver um problema clássico de otimização em grafos relacionado à complexidade computacional.

---

# Problema Proposto — Vertex Cover

Dado um grafo não direcionado:

Encontrar o menor conjunto de vértices capaz de cobrir todas as arestas do grafo.

Ou seja:

Para cada aresta do grafo, pelo menos uma das extremidades deve pertencer ao conjunto escolhido.

O problema de Vertex Cover pertence à Teoria da Complexidade Computacional e faz parte da classe dos problemas NP-Completos.

---

# Objetivo do Exercício

O sistema desenvolvido possui os seguintes objetivos:

- representar a rede utilizando grafos;
- ler dinamicamente vértices e arestas;
- determinar uma solução para o problema de Vertex Cover;
- exibir os vértices selecionados;
- informar o tamanho da cobertura encontrada;
- apresentar análise de complexidade do algoritmo.

---

# Tecnologias Utilizadas

- Java
- Estruturas de Dados
- Grafos
- Algoritmos Gulosos
- Git e GitHub

---

# Estrutura do Projeto

```text
war-room-vertex-cover/
├──.settings/
├── bin
├── src/
│   └── Trabalho01/
│       └── WarRoomVertexCover.java
│       └── module-info.java
│ 
├── .classpath
├── .project
├── README.md
└
```

---

# Como Executar o Projeto

## 1. Clonar o repositório

```bash
git clone https://github.com/MatheusAlexanderAlves/war-room-vertex-cover.git
```

---

## 2. Abrir no Eclipse

1. Abra o Eclipse
2. Clique em:

```text
File → Import
```

3. Escolha:

```text
Existing Projects into Workspace
```

4. Selecione a pasta clonada do projeto
5. Clique em Finish

---

## 3. Executar o sistema

Abra o arquivo:

```text
WarRoomVertexCover.java
```

Depois:

```text
Run → Run As → Java Application
```

---

# Funcionamento do Algoritmo

O algoritmo implementado utiliza uma abordagem gulosa aproximada para resolver o problema de Vertex Cover.

O funcionamento ocorre da seguinte forma:

1. Seleciona uma aresta do grafo;
2. Adiciona seus vértices ao conjunto cobertura;
3. Remove todas as arestas já cobertas;
4. Repete o processo até que não existam mais arestas.

Essa abordagem fornece uma solução aproximada eficiente para um problema NP-Completo.

---

# Complexidade do Algoritmo

A implementação possui complexidade aproximada:

```text
O(E)
```

Onde:

- E representa o número de arestas do grafo.

---

# Exemplo de Execução — Rede Pequena

## Entrada

```text
Quantidade de vértices: 5
Quantidade de arestas: 4

0 1
1 2
2 3
3 4
```

## Saída

```text
=== RESULTADO ===

Vértices escolhidos:
Vértice 0
Vértice 1
Vértice 2
Vértice 3

Tamanho da cobertura: 4
```
<img width="593" height="563" alt="image" src="https://github.com/user-attachments/assets/1f177435-1b0f-4d89-98c4-7dd851369a3c" />

---

# Exemplo de Execução — Rede Corporativa

## Entrada

```text
Quantidade de vértices: 8
Quantidade de arestas: 10

0 1
0 2
1 3
2 3
3 4
4 5
4 6
5 7
6 7
1 7
```

## Saída

```text
=== RESULTADO ===

Vértices escolhidos:
Vértice 0
Vértice 1
Vértice 2
Vértice 3
Vértice 4
Vértice 5
Vértice 6
Vértice 7

Tamanho da cobertura: 8
```
<img width="538" height="739" alt="image" src="https://github.com/user-attachments/assets/862cbcea-cdf9-41a2-a577-de957feba969" />

---

# Funcionalidades

- Entrada dinâmica de grafos
- Representação de rede computacional
- Resolução do problema Vertex Cover
- Exibição da cobertura encontrada
- Simulação de War Room
- Análise de complexidade computacional

---

# Autor

Projeto desenvolvido por Matheus Alexander Alves para a disciplina de Estruturas de Dados II.
