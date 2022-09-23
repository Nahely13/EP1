/*Crear tabla Categorias*/
create table Categorias(
	idCategoria int,
	nombre  varchar(40),
	descripcion varchar (255)
)

/*Agregar PK a idCategoria*/
alter table Categorias add primary key (idCategoria)

/*Not null y autoincremental*/
ALTER TABLE NahelyEP1.Categorias MODIFY COLUMN idCategoria int(11) DEFAULT NULL auto_increment NOT NULL;

/*Insertar Categorias*/
insert into Categorias (nombre, descripcion)
values ('GOLOSINAS','Galletas, Chocolates, Caramelos, Toffes');

insert into Categorias (nombre, descripcion)
values ('LICORES','Vinos, Whiskies');

/*Este se agregará mediante Java*/
/*insert into Categorias (nombre, descripcion)
values ('LIMPIEZA','Detergentes, Desinfectantes, Accesorios');*/

select * from Categorias;

/*Crear tabla Productos donde descontinuado = 1 verdadero y descontinuado = 0 es falso*/
create table Productos(
	idProducto int,
	idCategoria int,
	nombre  varchar(255),
	unidadMedida varchar (40),
	precio double,
	stock smallint
)

/*Agregar PK a idProducto*/
alter table Productos add primary key (idProducto)

/*Agregar FK a idCategoria*/
ALTER TABLE NahelyEP1.productos ADD CONSTRAINT productos_FK FOREIGN KEY (idCategoria) REFERENCES NahelyEP1.categorias(idCategoria);

/*Not null y autoincremental*/
ALTER TABLE NahelyEP1.Productos MODIFY COLUMN idProducto int(11) DEFAULT NULL auto_increment NOT NULL;

/*Insertar valores Categoría: GOLOSINAS*/
insert into Productos (idCategoria, nombre, unidadMedida, precio, stock)
values (1,'Gomitas Grissly Osos','Bolsa 90gr',5.90,74);

insert into Productos (idCategoria, nombre, unidadMedida, precio, stock)
values (1,'Vizzio Chocolate','Caja 131gr',7.90,26);

/*Este se agregará mediante Java*/
/*insert into Productos (idCategoria, nombre, unidadMedida, precio, stock)
values (1,'Caramelo Perita','Bolsa 380gr',6.30,51);*/


/*Insertar valores Categoría: LICORES*/
insert into Productos (idCategoria, nombre, unidadMedida, precio, stock)
values (2,'Vodka ABSOLUT','Botella de 1L',72.90,37);

insert into Productos (idCategoria, nombre, unidadMedida, precio, stock)
values (2,'Whisky JOHNNIE WALKER Black Label','Botella de 750ml',124.90,18);


/*Consultar tabla*/
select * from Productos


/*Listar Productos por Categoría*/
create procedure listarProductosPorCat (IN idCat INT)
begin
	select * from Productos where idCategoria = idCat;
end

/*Listar Productos*/
create procedure listarAllProducts()
begin
	select * from Productos;
end


call listarProductosPorCat(1);
call listarAllProducts();