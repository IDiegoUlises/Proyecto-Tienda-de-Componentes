-- para saber que tipo es
create table tipo_componente(
id_tipo int not null, --para guardar el tipo
descripcion varchar(30) not null, --pequeña descricpion

-- lo defino como primary key
constraint pk_tipo_componente primary key(id_tipo)
);

-- para guardar la tabla que incluye los componentes
create table componente(
id int not null AUTO_INCREMENT,
id_tipo int not null, -- para guardar el tipo de una llave foranea
estado_componente varchar(15) not null,
-- identificador_ID varchar(15) not null, -- ya lo incluye en el ID de la tabla no es necesario
marca_componente varchar(15) not null,
nombre_componente varchar(15) not null,
tipo_componente varchar(15) not null,
tipo_encapsulado varchar(15) not null,
int valor_resistencia int not null,
int tolerancia int not null,
int voltaje int not null,

constraint pk_componente primary key(id), -- para que sea llave primaria
constraint fk_componente foreign key(id_tipo)  --para enlazar con la otra tabla
);