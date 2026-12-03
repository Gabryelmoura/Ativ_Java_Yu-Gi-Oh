CREATE SCHEMA IF NOT EXISTS yugioh DEFAULT CHARACTER SET utf8mb4;
USE yugioh;

DROP TABLE IF EXISTS Duelo;
DROP TABLE IF EXISTS Confronto;
DROP TABLE IF EXISTS Estatistica;
DROP TABLE IF EXISTS Deck_Carta;
DROP TABLE IF EXISTS Duelista;
DROP TABLE IF EXISTS Cartas;
DROP TABLE IF EXISTS Deck;


CREATE TABLE Deck (
    idDeck       INT         NOT NULL AUTO_INCREMENT,
    nome         VARCHAR(45) NOT NULL,
    quantCartas  INT         NOT NULL DEFAULT 0,
    PRIMARY KEY (idDeck)
) ENGINE = InnoDB;

CREATE TABLE Cartas (
    idCartas       INT         NOT NULL AUTO_INCREMENT,
    nome           VARCHAR(45) NOT NULL,
    tipoCarta      VARCHAR(45) NOT NULL,
    elementoCarta  VARCHAR(45) NOT NULL,
    quantEstrelas  INT         NULL,
    efeito         TEXT        NULL,
    ataque         INT         NULL,
    defesa         INT         NULL,
    PRIMARY KEY (idCartas),
    UNIQUE KEY uk_Cartas_nome (nome)
) ENGINE = InnoDB;

CREATE TABLE Deck_Carta (
    Deck_idDeck      INT NOT NULL,
    Cartas_idCartas  INT NOT NULL,
    quantidade       INT NOT NULL DEFAULT 1,
    PRIMARY KEY (Deck_idDeck, Cartas_idCartas),
    CONSTRAINT fk_DeckCarta_Deck
        FOREIGN KEY (Deck_idDeck) REFERENCES Deck (idDeck)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_DeckCarta_Cartas
        FOREIGN KEY (Cartas_idCartas) REFERENCES Cartas (idCartas)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT ck_DeckCarta_quantidade CHECK (quantidade BETWEEN 1 AND 3)
) ENGINE = InnoDB;

CREATE TABLE Duelista (
    idDuelista   INT         NOT NULL AUTO_INCREMENT,
    nome         VARCHAR(45) NOT NULL,
    idade        INT         NOT NULL,
    Deck_idDeck  INT         NULL,
    PRIMARY KEY (idDuelista),
    UNIQUE KEY uk_Duelista_Deck (Deck_idDeck),
    CONSTRAINT fk_Duelista_Deck
        FOREIGN KEY (Deck_idDeck) REFERENCES Deck (idDeck)
        ON DELETE SET NULL ON UPDATE CASCADE,
    CONSTRAINT ck_Duelista_idade CHECK (idade > 0)
) ENGINE = InnoDB;

CREATE TABLE Estatistica (
    idEstatistica        INT NOT NULL AUTO_INCREMENT,
    quantVitoria         INT NOT NULL DEFAULT 0,
    quantEmpate          INT NOT NULL DEFAULT 0,
    quantDerrota         INT NOT NULL DEFAULT 0,
    totalPartidas        INT GENERATED ALWAYS AS (quantVitoria + quantEmpate + quantDerrota) STORED NOT NULL,
    Duelista_idDuelista  INT NOT NULL,
    PRIMARY KEY (idEstatistica),
    UNIQUE KEY uk_Estatistica_Duelista (Duelista_idDuelista),
    CONSTRAINT fk_Estatistica_Duelista
        FOREIGN KEY (Duelista_idDuelista) REFERENCES Duelista (idDuelista)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE Confronto (
    idConfronto           INT         NOT NULL AUTO_INCREMENT,
    resultadoPartida      VARCHAR(45) NOT NULL,
    Duelista1_idDuelista  INT         NOT NULL,
    Duelista2_idDuelista  INT         NOT NULL,
    Vencedor_idDuelista   INT         NULL,
    PRIMARY KEY (idConfronto),
    CONSTRAINT fk_Confronto_Duelista1
        FOREIGN KEY (Duelista1_idDuelista) REFERENCES Duelista (idDuelista),
    CONSTRAINT fk_Confronto_Duelista2
        FOREIGN KEY (Duelista2_idDuelista) REFERENCES Duelista (idDuelista),
    CONSTRAINT fk_Confronto_Vencedor
        FOREIGN KEY (Vencedor_idDuelista) REFERENCES Duelista (idDuelista),
    CONSTRAINT ck_Confronto_duelistas_diferentes
        CHECK (Duelista1_idDuelista <> Duelista2_idDuelista),
    CONSTRAINT ck_Confronto_vencedor
        CHECK (Vencedor_idDuelista IS NULL
               OR Vencedor_idDuelista IN (Duelista1_idDuelista, Duelista2_idDuelista))
) ENGINE = InnoDB;


CREATE TABLE Duelo (
    idDuelo                INT         NOT NULL AUTO_INCREMENT,
    dataDuelo              DATE        NOT NULL,
    `local`                VARCHAR(45) NOT NULL,
    Confronto_idConfronto  INT         NOT NULL,
    PRIMARY KEY (idDuelo),
    CONSTRAINT fk_Duelo_Confronto
        FOREIGN KEY (Confronto_idConfronto) REFERENCES Confronto (idConfronto)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB;