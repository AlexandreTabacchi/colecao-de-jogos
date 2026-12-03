CREATE DATABASE IF NOT EXISTS colecao_jogos;

USE colecao_jogos;

CREATE DATABASE IF NOT EXISTS colecao_jogos;

USE colecao_jogos;

CREATE TABLE IF NOT EXISTS jogo (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(150) NOT NULL,
    genero VARCHAR(30) NOT NULL,
    plataforma VARCHAR(50) NOT NULL,
    anoLancamento INT NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    tipo VARCHAR(10) NOT NULL,
    tipoMidia VARCHAR(50),
    estadoConservacao VARCHAR(50),
    lojaDigital VARCHAR(50),
    tamanhoGB DECIMAL(10,2)
);

    INSERT INTO jogo
        (titulo, genero, plataforma, anoLancamento, preco)
    VALUES
        ('Red Dead Redemption 2', 'AVENTURA', 'PC', 2018, 149.90),
        ('Elden Ring', 'RPG', 'PS5', 2022, 299.90);

    SELECT * FROM jogo;
);
