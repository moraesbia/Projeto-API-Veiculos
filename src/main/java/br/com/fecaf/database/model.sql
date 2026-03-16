CREATE DATABASE db_contatos;

USE db_contatos;

CREATE TABLE tbl_contatos (
                              id int NOT NULL auto_increment,
                              nome varchar (45) NOT NULL,
                              telefone long,
                              email varchar (45) NOT NULL,
                              favorito boolean,
                              foto varchar (200) NOT NULL,
                              primary key (id)
);

INSERT INTO tbl_contatos(id, nome, telefone, email, favorito, foto)values
                                                                       (0, "Maria da Silva", 11970707070, "maria@teste.com", false, "https://images.pexels.com/photos/1181686/pexels-photo-1181686.jpeg?_gl=1*1y816ml*_ga*MTUxNjI1NjQ3MS4xNzczNTE0MDU0*_ga_8JE65Q40S6*czE3NzM2NjQ3NTYkbzIkZzEkdDE3NzM2NjQ3NjkkajQ3JGwwJGgw"),
                                                                       (0, "Jose Maria", 11950505050, "jose@teste.com", false, "https://images.pexels.com/photos/7682203/pexels-photo-7682203.jpeg?_gl=1*wc8riq*_ga*MTUxNjI1NjQ3MS4xNzczNTE0MDU0*_ga_8JE65Q40S6*czE3NzM2NjQ3NTYkbzIkZzEkdDE3NzM2NjQ3OTQkajIyJGwwJGgw"),
                                                                       (0, "Maria Jose", 11920202020, "maria@teste.com", false, "https://images.pexels.com/photos/8117531/pexels-photo-8117531.jpeg?_gl=1*179n9md*_ga*MTUxNjI1NjQ3MS4xNzczNTE0MDU0*_ga_8JE65Q40S6*czE3NzM2NjQ3NTYkbzIkZzEkdDE3NzM2NjQ4MzIkajU5JGwwJGgw");

Select * from tbl_contatos;