-- monitoramento ambiental com dados orbitais


-- drop das tabelas (ordem inversa por causa das FKs)
DROP TABLE ALERTAS_AMBIENTAIS    CASCADE CONSTRAINTS;
DROP TABLE RELATORIOS_AMBIENTAIS CASCADE CONSTRAINTS;
DROP TABLE ANALISES_AMBIENTAIS   CASCADE CONSTRAINTS;
DROP TABLE AREAS_MONITORADAS     CASCADE CONSTRAINTS;
DROP TABLE ORGANIZACOES          CASCADE CONSTRAINTS;


-- criacao das tabelas

CREATE TABLE ORGANIZACOES (
    id_organizacao  NUMBER(10)      NOT NULL,
    nome            VARCHAR2(150)   NOT NULL,
    tipo            VARCHAR2(100)   NOT NULL,
    cnpj            VARCHAR2(18)    NOT NULL,
    email           VARCHAR2(150)   NOT NULL,
    senha           VARCHAR2(255)   NOT NULL,
    status_conta    VARCHAR2(20)    NOT NULL
);

CREATE TABLE AREAS_MONITORADAS (
    id_area                 NUMBER(10)      NOT NULL,
    id_organizacao          NUMBER(10)      NOT NULL,
    nome                    VARCHAR2(150)   NOT NULL,
    estado                  VARCHAR2(2)     NOT NULL,
    bioma                   VARCHAR2(100)   NOT NULL,
    tamanho_hectares        NUMBER(10, 2)   NOT NULL,
    objetivo_monitoramento  VARCHAR2(255)   NOT NULL,
    status                  VARCHAR2(50)    NOT NULL,
    imagem                  VARCHAR2(500)
);

CREATE TABLE ANALISES_AMBIENTAIS (
    id_analise          NUMBER(10)      NOT NULL,
    id_area             NUMBER(10)      NOT NULL,
    data_analise        DATE            NOT NULL,
    cobertura_vegetal   NUMBER(5, 2)    NOT NULL,
    risco_desmatamento  VARCHAR2(10)    NOT NULL,
    risco_queimada      VARCHAR2(10)    NOT NULL,
    carbono_preservado  NUMBER(10, 2)   NOT NULL,
    indice_verde        NUMBER(3)       NOT NULL,
    fonte_simulada      VARCHAR2(100)
);

CREATE TABLE ALERTAS_AMBIENTAIS (
    id_alerta   NUMBER(10)      NOT NULL,
    id_analise  NUMBER(10)      NOT NULL,
    id_area     NUMBER(10)      NOT NULL,
    tipo        VARCHAR2(100)   NOT NULL,
    severidade  VARCHAR2(10)    NOT NULL,
    descricao   VARCHAR2(500)   NOT NULL,
    data_alerta DATE            NOT NULL,
    status      VARCHAR2(20)    NOT NULL
);

CREATE TABLE RELATORIOS_AMBIENTAIS (
    id_relatorio    NUMBER(10)      NOT NULL,
    id_area         NUMBER(10)      NOT NULL,
    data_geracao    DATE            NOT NULL,
    resumo          VARCHAR2(1000)  NOT NULL,
    recomendacao    VARCHAR2(1000)  NOT NULL
);


-- chaves primarias
ALTER TABLE ORGANIZACOES          ADD CONSTRAINT PK_ORGANIZACOES          PRIMARY KEY (id_organizacao);
ALTER TABLE AREAS_MONITORADAS     ADD CONSTRAINT PK_AREAS_MONITORADAS     PRIMARY KEY (id_area);
ALTER TABLE ANALISES_AMBIENTAIS   ADD CONSTRAINT PK_ANALISES_AMBIENTAIS   PRIMARY KEY (id_analise);
ALTER TABLE ALERTAS_AMBIENTAIS    ADD CONSTRAINT PK_ALERTAS_AMBIENTAIS    PRIMARY KEY (id_alerta);
ALTER TABLE RELATORIOS_AMBIENTAIS ADD CONSTRAINT PK_RELATORIOS_AMBIENTAIS PRIMARY KEY (id_relatorio);


-- chaves estrangeiras
ALTER TABLE AREAS_MONITORADAS
    ADD CONSTRAINT FK_AREAS_ORGANIZACAO
    FOREIGN KEY (id_organizacao) REFERENCES ORGANIZACOES (id_organizacao);

ALTER TABLE ANALISES_AMBIENTAIS
    ADD CONSTRAINT FK_ANALISES_AREA
    FOREIGN KEY (id_area) REFERENCES AREAS_MONITORADAS (id_area);

ALTER TABLE ALERTAS_AMBIENTAIS
    ADD CONSTRAINT FK_ALERTAS_ANALISE
    FOREIGN KEY (id_analise) REFERENCES ANALISES_AMBIENTAIS (id_analise);

ALTER TABLE ALERTAS_AMBIENTAIS
    ADD CONSTRAINT FK_ALERTAS_AREA
    FOREIGN KEY (id_area) REFERENCES AREAS_MONITORADAS (id_area);

ALTER TABLE RELATORIOS_AMBIENTAIS
    ADD CONSTRAINT FK_RELATORIOS_AREA
    FOREIGN KEY (id_area) REFERENCES AREAS_MONITORADAS (id_area);


-- restricoes de unicidade
ALTER TABLE ORGANIZACOES ADD CONSTRAINT UQ_ORGANIZACOES_EMAIL UNIQUE (email);
ALTER TABLE ORGANIZACOES ADD CONSTRAINT UQ_ORGANIZACOES_CNPJ  UNIQUE (cnpj);


-- restricoes de dominio
ALTER TABLE ORGANIZACOES
    ADD CONSTRAINT CHK_ORGANIZACOES_STATUS
    CHECK (status_conta IN ('Ativa', 'Inativa', 'Suspensa'));

ALTER TABLE AREAS_MONITORADAS
    ADD CONSTRAINT CHK_AREAS_STATUS
    CHECK (status IN ('Estavel', 'Monitorando', 'Aguardando analise orbital', 'Atencao', 'Critico'));

ALTER TABLE ALERTAS_AMBIENTAIS
    ADD CONSTRAINT CHK_ALERTAS_STATUS
    CHECK (status IN ('Ativo', 'Resolvido', 'Em analise'));

ALTER TABLE ALERTAS_AMBIENTAIS
    ADD CONSTRAINT CHK_ALERTAS_SEVERIDADE
    CHECK (severidade IN ('Baixa', 'Media', 'Alta', 'Critica'));

ALTER TABLE ANALISES_AMBIENTAIS
    ADD CONSTRAINT CHK_ANALISES_RISCO_DESMATAMENTO
    CHECK (risco_desmatamento IN ('Baixo', 'Medio', 'Alto'));

ALTER TABLE ANALISES_AMBIENTAIS
    ADD CONSTRAINT CHK_ANALISES_RISCO_QUEIMADA
    CHECK (risco_queimada IN ('Baixo', 'Medio', 'Alto'));

ALTER TABLE ANALISES_AMBIENTAIS
    ADD CONSTRAINT CHK_ANALISES_COBERTURA
    CHECK (cobertura_vegetal BETWEEN 0 AND 100);

ALTER TABLE ANALISES_AMBIENTAIS
    ADD CONSTRAINT CHK_ANALISES_INDICE_VERDE
    CHECK (indice_verde BETWEEN 0 AND 100);

ALTER TABLE ANALISES_AMBIENTAIS
    ADD CONSTRAINT CHK_ANALISES_CARBONO
    CHECK (carbono_preservado >= 0);

ALTER TABLE AREAS_MONITORADAS
    ADD CONSTRAINT CHK_AREAS_HECTARES
    CHECK (tamanho_hectares > 0);


-- dados de teste

INSERT INTO ORGANIZACOES (id_organizacao, nome, tipo, cnpj, email, senha, status_conta) VALUES (
    1, 'Fazenda Vale Verde', 'Fazenda', '12.345.678/0001-90',
    'fazenda@carbontrack.com', 'hash_senha_001', 'Ativa'
);
INSERT INTO ORGANIZACOES (id_organizacao, nome, tipo, cnpj, email, senha, status_conta) VALUES (
    2, 'Instituto Verde Vivo', 'ONG Ambiental', '23.456.789/0001-80',
    'ong@carbontrack.com', 'hash_senha_002', 'Ativa'
);
INSERT INTO ORGANIZACOES (id_organizacao, nome, tipo, cnpj, email, senha, status_conta) VALUES (
    3, 'Secretaria Ambiental da Amazonia', 'Governo', '34.567.890/0001-70',
    'governo@carbontrack.com', 'hash_senha_003', 'Ativa'
);

INSERT INTO AREAS_MONITORADAS (id_area, id_organizacao, nome, estado, bioma, tamanho_hectares, objetivo_monitoramento, status) VALUES (
    1, 1, 'Reserva Legal Norte', 'GO', 'Cerrado', 320.00,
    'Monitorar reserva legal, cobertura vegetal e risco de queimada na propriedade.', 'Atencao'
);
INSERT INTO AREAS_MONITORADAS (id_area, id_organizacao, nome, estado, bioma, tamanho_hectares, objetivo_monitoramento, status) VALUES (
    2, 2, 'Mata Atlantica Protegida', 'BA', 'Mata Atlantica', 850.00,
    'Acompanhar preservacao ambiental e identificar possiveis sinais de degradacao.', 'Estavel'
);
INSERT INTO AREAS_MONITORADAS (id_area, id_organizacao, nome, estado, bioma, tamanho_hectares, objetivo_monitoramento, status) VALUES (
    3, 2, 'Corredor Verde Sul', 'PR', 'Mata Atlantica', 430.00,
    'Monitorar recuperacao ambiental e conectividade entre areas verdes.', 'Monitorando'
);
INSERT INTO AREAS_MONITORADAS (id_area, id_organizacao, nome, estado, bioma, tamanho_hectares, objetivo_monitoramento, status) VALUES (
    4, 3, 'Trecho Amazonia A-17', 'AM', 'Amazonia', 2500.00,
    'Fiscalizar possivel perda de cobertura vegetal em area critica.', 'Critico'
);
INSERT INTO AREAS_MONITORADAS (id_area, id_organizacao, nome, estado, bioma, tamanho_hectares, objetivo_monitoramento, status) VALUES (
    5, 3, 'Reserva Rio Norte', 'PA', 'Amazonia', 1800.00,
    'Acompanhar risco de queimada e pressao de desmatamento.', 'Atencao'
);
INSERT INTO AREAS_MONITORADAS (id_area, id_organizacao, nome, estado, bioma, tamanho_hectares, objetivo_monitoramento, status) VALUES (
    6, 3, 'Zona de Fiscalizacao Leste', 'MT', 'Amazonia', 3200.00,
    'Monitoramento preventivo de grande extensao territorial.', 'Monitorando'
);

INSERT INTO ANALISES_AMBIENTAIS (id_analise, id_area, data_analise, cobertura_vegetal, risco_desmatamento, risco_queimada, carbono_preservado, indice_verde, fonte_simulada) VALUES (
    1, 1, DATE '2026-06-01', 74.00, 'Medio', 'Alto', 180.00, 74, 'Sentinel-2'
);
INSERT INTO ANALISES_AMBIENTAIS (id_analise, id_area, data_analise, cobertura_vegetal, risco_desmatamento, risco_queimada, carbono_preservado, indice_verde, fonte_simulada) VALUES (
    2, 2, DATE '2026-06-01', 91.00, 'Baixo', 'Baixo', 620.00, 91, 'Sentinel-2'
);
INSERT INTO ANALISES_AMBIENTAIS (id_analise, id_area, data_analise, cobertura_vegetal, risco_desmatamento, risco_queimada, carbono_preservado, indice_verde, fonte_simulada) VALUES (
    3, 3, DATE '2026-06-01', 78.00, 'Medio', 'Baixo', 310.00, 78, 'Sentinel-2'
);
INSERT INTO ANALISES_AMBIENTAIS (id_analise, id_area, data_analise, cobertura_vegetal, risco_desmatamento, risco_queimada, carbono_preservado, indice_verde, fonte_simulada) VALUES (
    4, 4, DATE '2026-06-01', 63.00, 'Alto', 'Medio', 1400.00, 58, 'Sentinel-2'
);
INSERT INTO ANALISES_AMBIENTAIS (id_analise, id_area, data_analise, cobertura_vegetal, risco_desmatamento, risco_queimada, carbono_preservado, indice_verde, fonte_simulada) VALUES (
    5, 5, DATE '2026-06-01', 71.00, 'Medio', 'Alto', 1050.00, 69, 'Sentinel-2'
);
INSERT INTO ANALISES_AMBIENTAIS (id_analise, id_area, data_analise, cobertura_vegetal, risco_desmatamento, risco_queimada, carbono_preservado, indice_verde, fonte_simulada) VALUES (
    6, 6, DATE '2026-06-01', 84.00, 'Baixo', 'Medio', 1900.00, 82, 'Sentinel-2'
);

INSERT INTO ALERTAS_AMBIENTAIS (id_alerta, id_analise, id_area, tipo, severidade, descricao, data_alerta, status) VALUES (
    1, 1, 1, 'Risco de queimada', 'Alta',
    'Foi identificado risco elevado de queimada na area monitorada, exigindo acompanhamento preventivo.',
    DATE '2026-06-01', 'Ativo'
);
INSERT INTO ALERTAS_AMBIENTAIS (id_alerta, id_analise, id_area, tipo, severidade, descricao, data_alerta, status) VALUES (
    2, 3, 3, 'Reducao de cobertura vegetal', 'Media',
    'A analise identificou reducao moderada na cobertura vegetal da area, recomendando novo acompanhamento.',
    DATE '2026-06-01', 'Em analise'
);
INSERT INTO ALERTAS_AMBIENTAIS (id_alerta, id_analise, id_area, tipo, severidade, descricao, data_alerta, status) VALUES (
    3, 4, 4, 'Possivel desmatamento', 'Critica',
    'A analise indicou risco alto de desmatamento em trecho monitorado da Amazonia.',
    DATE '2026-06-01', 'Ativo'
);
INSERT INTO ALERTAS_AMBIENTAIS (id_alerta, id_analise, id_area, tipo, severidade, descricao, data_alerta, status) VALUES (
    4, 4, 4, 'Perda de cobertura vegetal', 'Alta',
    'Foi identificada reducao significativa na cobertura vegetal da area monitorada.',
    DATE '2026-06-01', 'Ativo'
);
INSERT INTO ALERTAS_AMBIENTAIS (id_alerta, id_analise, id_area, tipo, severidade, descricao, data_alerta, status) VALUES (
    5, 5, 5, 'Risco de queimada', 'Alta',
    'A regiao apresenta risco elevado de queimada, exigindo prioridade de monitoramento.',
    DATE '2026-06-01', 'Ativo'
);
INSERT INTO ALERTAS_AMBIENTAIS (id_alerta, id_analise, id_area, tipo, severidade, descricao, data_alerta, status) VALUES (
    6, 6, 6, 'Monitoramento preventivo', 'Media',
    'A area apresenta risco moderado e deve continuar em acompanhamento preventivo.',
    DATE '2026-06-01', 'Em analise'
);

INSERT INTO RELATORIOS_AMBIENTAIS (id_relatorio, id_area, data_geracao, resumo, recomendacao) VALUES (
    1, 1, DATE '2026-06-01',
    'A Reserva Legal Norte apresenta cobertura vegetal moderada, mas possui risco elevado de queimada.',
    'Recomenda-se monitoramento continuo, reforco na prevencao contra queimadas e nova analise orbital nos proximos dias.'
);
INSERT INTO RELATORIOS_AMBIENTAIS (id_relatorio, id_area, data_geracao, resumo, recomendacao) VALUES (
    2, 2, DATE '2026-06-01',
    'A Mata Atlantica Protegida apresenta alta cobertura vegetal e baixo risco ambiental no momento.',
    'Manter o acompanhamento periodico e utilizar os dados como evidencia de preservacao ambiental.'
);
INSERT INTO RELATORIOS_AMBIENTAIS (id_relatorio, id_area, data_geracao, resumo, recomendacao) VALUES (
    3, 3, DATE '2026-06-01',
    'O Corredor Verde Sul apresenta boa cobertura vegetal, porem ha sinais moderados de reducao na vegetacao.',
    'Realizar nova analise ambiental e acompanhar a recuperacao da area nos proximos ciclos de monitoramento.'
);
INSERT INTO RELATORIOS_AMBIENTAIS (id_relatorio, id_area, data_geracao, resumo, recomendacao) VALUES (
    4, 4, DATE '2026-06-01',
    'O Trecho Amazonia A-17 apresenta situacao critica, com risco alto de desmatamento e reducao significativa da cobertura vegetal.',
    'Priorizar fiscalizacao ambiental, solicitar nova analise orbital e acompanhar alertas ativos da regiao.'
);
INSERT INTO RELATORIOS_AMBIENTAIS (id_relatorio, id_area, data_geracao, resumo, recomendacao) VALUES (
    5, 5, DATE '2026-06-01',
    'A Reserva Rio Norte apresenta estado de atencao, com risco elevado de queimada e pressao moderada de desmatamento.',
    'Reforcar o monitoramento preventivo e acompanhar focos de calor na regiao.'
);
INSERT INTO RELATORIOS_AMBIENTAIS (id_relatorio, id_area, data_geracao, resumo, recomendacao) VALUES (
    6, 6, DATE '2026-06-01',
    'A Zona de Fiscalizacao Leste apresenta boa cobertura vegetal, mas ainda exige acompanhamento preventivo.',
    'Manter o monitoramento regular e comparar os proximos dados orbitais para identificar possiveis alteracoes.'
);

COMMIT;


-- consultas de validacao

SELECT id_organizacao, nome, tipo, cnpj, email, status_conta
FROM ORGANIZACOES
ORDER BY id_organizacao;

SELECT o.nome AS organizacao, a.id_area, a.nome AS area, a.estado, a.bioma, a.tamanho_hectares, a.status
FROM AREAS_MONITORADAS a
JOIN ORGANIZACOES o ON o.id_organizacao = a.id_organizacao
ORDER BY o.nome, a.nome;

SELECT am.nome AS area, an.id_analise, an.data_analise, an.cobertura_vegetal,
       an.risco_desmatamento, an.risco_queimada, an.carbono_preservado, an.indice_verde, an.fonte_simulada
FROM ANALISES_AMBIENTAIS an
JOIN AREAS_MONITORADAS am ON am.id_area = an.id_area
ORDER BY am.nome, an.data_analise;

SELECT al.id_alerta, am.nome AS area, al.tipo, al.severidade, al.data_alerta, al.status, al.descricao
FROM ALERTAS_AMBIENTAIS al
JOIN AREAS_MONITORADAS am ON am.id_area = al.id_area
WHERE al.status = 'Ativo'
ORDER BY al.severidade DESC, al.data_alerta;

SELECT r.id_relatorio, am.nome AS area, o.nome AS organizacao, r.data_geracao, r.resumo, r.recomendacao
FROM RELATORIOS_AMBIENTAIS r
JOIN AREAS_MONITORADAS am ON am.id_area       = r.id_area
JOIN ORGANIZACOES o       ON o.id_organizacao = am.id_organizacao
ORDER BY r.data_geracao DESC;
