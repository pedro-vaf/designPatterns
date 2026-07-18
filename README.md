# Avaliacao III - Padrões de Projeto

Esta solução separa o motor técnico (`Timeline`) do domínio comercial. A `Timeline`
continua sabendo renderizar e calcular sua duração; os produtos comerciais apenas
delegam a ela as consultas técnicas.

## Questão I - Composite + Builder

### Composite

O Composite foi escolhido porque o carrinho precisa tratar um produto avulso e uma
árvore de pacotes pela mesma interface. O cliente chama `getPreco()` e `getDuracao()`
sem descobrir se recebeu uma folha ou uma composição. Novos tipos comerciais podem
ser adicionados implementando `ConteudoComercial`.

Participantes:

- **Component:** `ConteudoComercial`, contrato comum de título, preço e duração.
- **Leaf:** `Filme` e `Episodio`, produtos indivisiveis que delegam a duração para a
  `Timeline` interna.
- **Composite:** `Pacote`, que guarda uma lista de `ConteudoComercial`, permitindo
  pacotes dentro de pacotes; `Serie`, que agrega episodios.
- **Client:** `ClienteAval3`, que usa todos os componentes de modo uniforme.

Cada Composite soma recursivamente duração e preço. O desconto pertence ao próprio
agrupamento: primeiro os filhos calculam os seus valores e depois o agrupamento aplica
o seu desconto. Assim, em pacotes aninhados, cada promoção preserva a sua própria regra.

### Builder

O Builder foi combinado ao Composite para impedir construtores gigantes e dificeis
de ler durante a montagem da árvore promocional.

Participantes:

- **Builder:** `PacoteBuilder` e `SerieBuilder`, com os passos fluentes `adicionar`,
  `comDesconto` e `build`.
- **Product:** `Pacote` e `Serie`.
- **Client:** `ClienteAval3`, responsavel por escolher e encadear os passos. Um
  Director não é necessário porque cada promoção possui uma composicao diferente.

Os builders validam desconto e impedem a criação de agrupamentos vazios. Os produtos
fazem cópia defensiva das listas para que uma alteração posterior no builder não
modifique silenciosamente o objeto construido.

## Questao II - Visitor

O Visitor foi escolhido porque os tipos de elementos (`MP3`, `Video`, `Filme`,
`Episodio`, `Serie` e `Pacote`) são relativamente estaveis, enquanto novas operacoes
analiticas surgem com frequencia. Cada nova operacao agora e uma nova classe Visitor;
não e preciso inserir XML, calculos ou relatorios dentro das entidades de dominio.

Participantes:

- **Visitor:** `PlaylistItemVisitor<R>`, que declara uma visita para cada tipo.
- **ConcreteVisitor:** `LarguraBandaVisitor`, `RelatorioNomesVisitor` e
  `XmlExportVisitor`.
- **Element:** `PlaylistItem`, que declara `accept`.
- **ConcreteElement:** `MP3`, `Video`, `Filme`, `Episodio`, `Serie`, `Pacote` e
  `Playlist`, que encaminham `accept` para a sobrecarga correta do Visitor.
- **ObjectStructure:** `Playlist`, que mantem os elementos de topo. `Pacote` e
  `Serie` expoem visoes somente de leitura de seus filhos para a travessia recursiva.
- **Client:** `ClienteAval3`, que escolhe qual operacao aplicar.

O retorno generico `R` permite que uma mesma infraestrutura produza resultados de
tipos distintos: `Double` para banda, `List<String>` para nomes e `String` para XML.
O `XmlExportVisitor` tambem escapa caracteres reservados, evitando XML invalido.

## Como executar

A partir da pasta `AvaliacaoIII.Base`, compile os arquivos Java para uma pasta de
saida e execute:

```text
br.edu.ifba.inf011.model.ClienteAval3
```

Para executar as verificações automatizadas sem bibliotecas externas, use:

```text
br.edu.ifba.inf011.model.Avaliacao3Test
```
