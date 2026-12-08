-- para crear la base de datos la borra si existe
drop DATABASE IF EXISTS tienda;
create DATABASE tienda;
use tienda;

-- para saber que tipo es
create table tipo_componente(
id_tipo int not null, -- para guardar el tipo
descripcion varchar(30) not null, -- pequeña descricpion

-- lo defino como primary key
constraint pk_tipo_componente primary key(id_tipo)
);

-- agregar las tablas porque estan enlazadas
INSERT INTO tipo_componente (id_tipo, descripcion) VALUES
(1, 'Resistencia'),
(2, 'Bobina');

-- para guardar la tabla que incluye los componentes
create table componente(
id int not null AUTO_INCREMENT,
id_tipo int not null,
nombre_componente varchar(35) not null,
estado_componente varchar(35) not null,
marca_componente varchar(35) not null,
tipo_componente varchar(35) not null,
tipo_encapsulado varchar(35) not null,
valor_resistencia int null,
voltaje int not null,
tolerancia int not null,

constraint pk_componente primary key(id), -- para que sea llave primaria
constraint fk_componente foreign key (id_tipo) references tipo_componente(id_tipo) -- para enlazar con la otra tabla
);