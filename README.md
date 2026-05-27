# Problema do Metrô de Paris com A\*

Este projeto implementa a busca A\* (A-star) para encontrar um caminho entre duas estações de metrô, considerando:

- tempo de deslocamento entre estações;
- custo adicional por troca de linha.

O objetivo é simular um problema clássico de Inteligência Artificial de busca em grafos com heurística.

## Objetivo

Encontrar o caminho de menor custo entre uma estação de origem e uma estação de destino no mapa simplificado do metrô.

## Como o custo é calculado

Para cada transição entre estações:

- `tempo_viagem = distancia * 2`
- `custo_troca_linha = 5` (somente quando muda de linha)
- `g(n) = g(pai) + tempo_viagem + custo_troca_linha`
- `f(n) = g(n) + h(n)`

Onde:

- `g(n)` é o custo acumulado real até o nó `n`;
- `h(n)` é a heurística estimada até o destino;
- `f(n)` é a prioridade usada pela fila da busca A\*.

## Heurística usada

No programa principal, a heurística está definida para as estações `E1` até `E14` (com `E11 = 0` como destino-alvo usado no exemplo).

| Estação | h(n) |
| ------- | ---: |
| E1      |   40 |
| E2      |   35 |
| E3      |   30 |
| E4      |   20 |
| E5      |   15 |
| E6      |   10 |
| E7      |   12 |
| E8      |   18 |
| E9      |   16 |
| E10     |   25 |
| E11     |    0 |
| E12     |    9 |
| E13     |   14 |
| E14     |   20 |

## Estrutura do projeto

```text
src/
	application/
		Program.java          # Entrada da aplicação (console)
	model/
		Connection.java       # Aresta do grafo (destino, distância, linha)
		MetroState.java       # Estado da busca A* (g, h, f, pai, linha atual)
		Station.java          # Classe reservada para expansão futura
	search/
		AStarSolver.java      # Algoritmo A*
	service/
		MetroMap.java         # Grafo do metrô e conexões bidirecionais
	util/
		SolutionPrinter.java  # Classe reservada para impressão detalhada
bin/                      # Saída da compilação
lib/                      # Bibliotecas externas (não utilizadas atualmente)
```

## Mapa do metrô (Mermaid)

```mermaid
graph LR
	E1((E1)) ---|11 / AZUL| E2((E2))
	E2 ---|9 / AZUL| E3((E3))
	E2 ---|11 / AMARELA| E9((E9))
	E2 ---|4 / VERDE| E10((E10))
	E3 ---|7 / AZUL| E4((E4))
	E3 ---|10 / AMARELA| E9
	E3 ---|19 / ROXA| E13((E13))
	E4 ---|14 / AZUL| E5((E5))
	E4 ---|16 / VERMELHA| E8((E8))
	E4 ---|12 / ROXA| E13
	E5 ---|3 / AZUL| E6((E6))
	E5 ---|2 / VERMELHA| E7((E7))
	E5 ---|33 / VERMELHA| E8
	E8 ---|10 / AMARELA| E9
	E8 ---|7 / VERDE| E12((E12))
	E9 ---|14 / AMARELA| E11((E11))
	E13 ---|5 / ROXA| E14((E14))
```

Formato dos rótulos: `distância / linha`.

## Pré-requisitos

- Java JDK 17+ (ou versão compatível com o seu ambiente)
- VS Code com extensão Java (opcional, mas recomendado)

## Como executar

### Opção 1: VS Code

1. Abra o projeto no VS Code.
2. Abra `src/application/Program.java`.
3. Clique em **Run** acima do método `main`.
4. Informe `Origem` e `Destino` no terminal integrado (ex.: `E1` e `E11`).

### Opção 2: Terminal (PowerShell)

No diretório raiz do projeto, execute:

```powershell
$files = Get-ChildItem -Path .\src -Recurse -Filter *.java |
	ForEach-Object { $_.FullName }

javac -d .\bin $files

java -cp .\bin application.Program
```

Se preferir, você pode compilar com um comando equivalente no seu shell de preferência, desde que os `.java` de `src` sejam enviados para o `javac` com saída em `bin`.

## Exemplo de uso

```text
Origem: E1
Destino: E11

Caminho encontrado:
[E1, E2, E9, E11]
Tempo total: 77.0 minutos
```

Observação: o caminho e o tempo variam conforme origem/destino escolhidos.
