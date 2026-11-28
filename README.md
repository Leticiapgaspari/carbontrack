# CarbonTrack Space

**Monitoramento ambiental com dados orbitais.**

Plataforma web para ONGs, fazendas e órgãos de governo acompanharem áreas de preservação, receberem alertas de risco ambiental e gerarem relatórios para apoiar decisões.

Global Solution FIAP 2026/1 · Engenharia de Software

## Links

- **Site publicado (Vercel):** https://carbontrack-fawn.vercel.app

## O problema

Quem cuida de uma área de preservação (uma reserva, um corredor ecológico, a reserva legal de uma fazenda) raramente tem uma visão contínua do que acontece nela. Desmatamento, perda de cobertura vegetal e risco de queimada costumam ser percebidos tarde, e as informações ficam espalhadas entre planilhas, relatórios e sistemas diferentes.

## A solução

O CarbonTrack Space reúne em um só painel as áreas monitoradas de cada organização, com indicadores ambientais calculados a partir de dados orbitais simulados, alertas automáticos e relatórios exportáveis em PDF.

> Projeto acadêmico: os dados de satélite são simulados e as análises têm caráter demonstrativo.

## Funcionalidades

- **Três perfis de organização:** Governo, ONG e Fazenda, cada um vendo só as próprias áreas.
- **Dashboard ambiental:** áreas monitoradas, alertas ativos, carbono preservado (tCO₂) e índice verde médio.
- **Áreas monitoradas:** detalhes de cada área, com bioma, tamanho, status e indicadores ambientais.
- **Cadastro de nova área.**
- **Análise orbital:** simula uma nova leitura de satélite, com cobertura vegetal, índice NDVI e risco de desmatamento e queimada.
- **Alertas ambientais** por severidade.
- **Relatórios** com download em PDF.
- **Interface responsiva**, do celular a monitores de 2560 px.

## Contas de demonstração

| Organização | E-mail | Senha |
|---|---|---|
| Governo | `governo@carbontrack.com` | `S123456` |
| ONG | `ong@carbontrack.com` | `O123456` |
| Fazenda | `fazenda@carbontrack.com` | `F123456` |

## Partes do projeto

O projeto foi entregue em três frentes, que hoje ficam reunidas neste repositório:

| Pasta | O que é | Tecnologias |
|---|---|---|
| [`frontend/`](frontend/) | Site publicado no Vercel | React 19, Vite, React Router, CSS Modules, Bootstrap, React Icons e Font Awesome |
| [`backend/`](backend/) | Sistema de console com as regras de negócio | Java com Programação Orientada a Objetos, em camadas (model, service, repository, menu) e dados em memória |
| [`database/`](database/) | Modelagem do banco de dados | Oracle, com 5 tabelas relacionais e carga de exemplo |

As três partes funcionam de forma independente: o site usa dados simulados no próprio front-end (`frontend/src/data/data.js`), o back-end roda no console e o banco é entregue como script SQL.

## Como rodar

### Front-end

Pré-requisito: Node.js 18 ou mais novo.

```bash
cd frontend
npm install
npm run dev
```

Abra o endereço que aparecer no terminal (normalmente http://localhost:5173).

### Back-end (Java)

Pré-requisito: JDK 17 ou mais novo.

```bash
cd backend
javac -d out src/Main.java src/model/*.java src/service/*.java src/repository/*.java src/menu/*.java
java -cp out Main
```

O login usa as mesmas contas de demonstração. Mais detalhes em [`backend/README.md`](backend/README.md).

### Banco de dados (Oracle)

No SQL Developer, conectado à sua conta Oracle, abra `database/carbontrack_space.sql` e execute com **F5 (Executar script)**. O script cria as tabelas e insere os dados de exemplo.

## Banco de dados

| Tabela | O que guarda |
|---|---|
| `ORGANIZACOES` | organizações (governo, ONG e fazenda), com CNPJ e dados de acesso |
| `AREAS_MONITORADAS` | áreas de cada organização, com estado, bioma, tamanho e status |
| `ANALISES_AMBIENTAIS` | leituras orbitais: cobertura vegetal, índice verde, riscos e carbono preservado |
| `ALERTAS_AMBIENTAIS` | alertas gerados pelas análises, com tipo e severidade |
| `RELATORIOS_AMBIENTAIS` | relatórios de cada área |

Uma organização tem várias áreas, e cada área recebe análises que podem gerar alertas.

## Diagramas

### Diagrama de classes (back-end)

![Diagrama de classes UML](docs/diagrama-classes-uml.png)

### Diagrama entidade-relacionamento

![Diagrama ER](docs/diagrama-er.png)

## Estrutura de pastas

```
carbontrack/
├── frontend/   site em React (publicado no Vercel)
├── backend/    sistema em Java (console)
├── database/   script SQL do Oracle e fonte do diagrama ER
└── docs/       diagramas em imagem
```

## Próximos passos

- Transformar o back-end Java em uma API REST conectada ao Oracle.
- Fazer o front-end consumir essa API no lugar dos dados simulados.
- Integrar dados reais de satélite, como os do Sentinel-2.

## Equipe

- Cristian Rezende de Almeida
- Felipe Vieira Espindola
- Letícia Santana Peixoto Gaspari
- Lucas Leite Tegner
- Marina Araujo T. Muniz Trindade
