create table emissoras (
    id bigint not null auto_increment,
    nome varchar(255),
    pais varchar(255),
    ano_fundacao int not null,
    canal varchar(255),
    descricao varchar(255),
    primary key (id)
) engine = InnoDB;

create table oscars (
    id bigint not null auto_increment,
    filme varchar(255),
    categoria varchar(255),
    ano int not null,
    diretor varchar(255),
    descricao varchar(255),
    primary key (id)
) engine = InnoDB;
