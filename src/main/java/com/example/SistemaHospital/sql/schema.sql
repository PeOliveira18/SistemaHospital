CREATE TABLE diagnosticos (
    iddiagnostico INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    idmedicao INT NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    data VARCHAR(255) NOT NULL,
    FOREIGN KEY (idmedicao) REFERENCES medicoes(idmedicao)
);

CREATE TABLE laboratorios (
    idlaboratorio INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    endereco VARCHAR(255) NOT NULL,
    telefone VARCHAR(255) NOT NULL,
    cnpj VARCHAR(255) NOT NULL
);

CREATE TABLE pacientes (
    idpaciente INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    iddiagnostico INT NOT NULL,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    endereco VARCHAR(255) NOT NULL,
    telefone VARCHAR(255) NOT NULL,
    sobrenome VARCHAR(255) NOT NULL,
    FOREIGN KEY (iddiagnostico) REFERENCES diagnosticos(iddiagnostico)
);

CREATE TABLE patologistas (
    idpatologista INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    idlaboratorio INT NOT NULL,
    nome VARCHAR(255) NOT NULL,
    sobrenome VARCHAR(255) NOT NULL,
    matricula VARCHAR(255) NOT NULL,
    FOREIGN KEY (idlaboratorio) REFERENCES laboratorios(idlaboratorio)
);

CREATE TABLE medicoes (
    idmedicao INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    idpatologista INT NOT NULL,
    idlaboratorio INT NOT NULL,
    largura VARCHAR(255),
    altura VARCHAR(255),
    FOREIGN KEY (idpatologista) REFERENCES patologistas(idpatologista),
    FOREIGN KEY (idlaboratorio) REFERENCES laboratorios(idlaboratorio)
);

