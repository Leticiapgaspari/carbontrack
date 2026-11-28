# CarbonTrack Space — Backend Java (Console)

Projeto desenvolvido para a **Global Solution FIAP — 2026/1**.
Sistema de **monitoramento ambiental por imagens orbitais simuladas**, executado
em **console**, **sem banco de dados** (dados em `ArrayList`), aplicando
**Programação Orientada a Objetos** com separação por responsabilidade.

## Estrutura do projeto

```
src/
├── Main.java                  -> Ponto de entrada (inicializa dados e menu)
├── model/                     -> Entidades (POO)
│   ├── Organizacao.java
│   ├── AreaMonitorada.java
│   ├── AnaliseAmbiental.java
│   ├── AlertaAmbiental.java
│   └── RelatorioAmbiental.java
├── service/                   -> Regras de negócio
│   ├── OrganizacaoService.java
│   ├── AreaService.java
│   ├── AnaliseService.java
│   ├── AlertaService.java
│   └── RelatorioService.java
├── repository/
│   └── DadosMock.java         -> ArrayLists estáticos populados automaticamente
└── menu/
    └── MenuPrincipal.java     -> Menu interativo (Scanner + switch case)
```

## Relacionamentos

- Uma **Organizacao** possui várias **AreaMonitorada**.
- Uma **AreaMonitorada** recebe uma **AnaliseAmbiental**, possui um
  **RelatorioAmbiental** e gera vários **AlertaAmbiental**.

## Diagrama de classes

![Diagrama de Classes UML - CarbonTrack Space](../docs/diagrama-classes-uml.png)

Fonte em Mermaid: [diagramas/diagrama-classes-carbontrack.mmd](diagramas/diagrama-classes-carbontrack.mmd).

## Como compilar e executar

A partir da pasta `backend/`:

```powershell
# Compilar (saída em out/)
javac -d out src/Main.java src/model/*.java src/service/*.java src/repository/*.java src/menu/*.java

# Executar
java -cp out Main
```

## Credenciais de acesso (dados mock)

| Organização                       | E-mail                   | Senha    |
|-----------------------------------|--------------------------|----------|
| Fazenda Vale Verde                | fazenda@carbontrack.com  | F123456  |
| Instituto Verde Vivo              | ong@carbontrack.com      | O123456  |
| Secretaria Ambiental da Amazônia  | governo@carbontrack.com  | S123456  |

## Menu

**Inicial**

```
1 - Login
2 - Listar Organizações
0 - Sair
```

**Após o login**

```
1 - Meu Perfil
2 - Minhas Áreas
3 - Detalhes de uma Área
4 - Cadastrar Nova Área
5 - Atualizar Status da Área
6 - Ver Análises Ambientais
7 - Ver Alertas Ambientais
8 - Ver Relatórios Ambientais
9 - Solicitar Nova Análise Orbital   (gera análise simulada com valores predefinidos)
0 - Logout
```

## Conceitos de POO aplicados

- Encapsulamento (atributos privados + getters/setters)
- Construtores (vazio e completo)
- `toString()` em todas as entidades
- Listas `ArrayList` como armazenamento em memória
- Menu com `Scanner` e `switch case`
- Separação por responsabilidade: `model` / `service` / `repository` / `menu`
