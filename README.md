# Java primeiros passos: Lógica de Programação e Algoritmos

Repositório com os exercícios que resolvi durante o curso introdutório **Java primeiros passos: Lógica de Programação e Algoritmos**, do professor Nélio Alves, na Udemy.

## Organização

O repositório contém dois projetos Java do IntelliJ IDEA e uma pasta de material de apoio:

| Pasta | Conteúdo |
| --- | --- |
| [`ExerciciosResolvidos`](ExerciciosResolvidos/src) | Exercícios resolvidos durante as aulas |
| [`ExerciciosPropostos`](ExerciciosPropostos/src) | Exercícios propostos: da plataforma [beecrowd](https://judge.beecrowd.com) (antigo URI Online Judge) e das listas em PDF do curso |
| [`Material`](Material) | Listas de exercícios e testes de mesa |

Em cada projeto, os exercícios são separados em pacotes numerados, na ordem dos tópicos do curso. Cada exercício é uma classe com seu próprio método `main`.

### Exercícios do beecrowd

Usados nos tópicos de estrutura sequencial, condicional e repetitiva. O número no nome da classe é o número do problema no beecrowd. Por exemplo, `Bee1001` é a solução do problema 1001.

### Exercícios das listas em PDF

A partir de vetores, os exercícios propostos vêm das listas em PDF do curso, que estão em [`Material/ListaDeExercicios`](Material/ListaDeExercicios):

| Lista | Pacote | Classes |
| --- | --- | --- |
| Vetores | `t04_vetores` | `Vetores01`, `Vetores02`... |
| Matrizes | `t05_matrizes` (em breve) | — |

O número no nome da classe corresponde ao número do exercício na lista. Por exemplo, `Vetores01` é a solução do exercício 1 da lista de vetores.

### Testes de mesa

A pasta [`Material/TestesDeMesa`](Material/TestesDeMesa) contém os testes de mesa em PDF. As resoluções serão adicionadas como imagens na subpasta `Resolução`.

## Tópicos

- [x] `t01_estruturasequencial`: Estrutura sequencial
- [x] `t02_estruturacondicional`: Estrutura condicional
- [x] `t03_estruturarepetitiva`: Estrutura repetitiva
- [x] `t04_vetores`: Vetores
- [ ] `t05_matrizes`: Matrizes

## Como executar

1. Tenha o JDK 21 ou superior instalado.
2. Clone o repositório.
3. No IntelliJ IDEA, abra a pasta `ExerciciosResolvidos` ou `ExerciciosPropostos`.
4. Abra a classe do exercício e execute o método `main`.

> Para enviar uma solução ao beecrowd, remova a linha `package` e renomeie a classe para `Main`.

## Créditos

- Curso, exercícios das aulas, listas de exercícios e testes de mesa: professor Nélio Alves
- Enunciados dos exercícios do beecrowd: beecrowd
