-- Insertar usuarios
INSERT INTO usuario (username, password, nombre, activo)
VALUES ('admin', '$2a$10$xwG5kvShiA11K4UXmSeYl.5oBpylFojhWRJ3CudSZtZvofL1DbxQG', 'Administrador', true);

INSERT INTO usuario_roles (usuario_id, rol)
VALUES (1, 'ROLE_ADMINISTRADOR');  -- Asumiendo que es el ID 1

INSERT INTO usuario (username, password, nombre, activo)
VALUES ('empleado', '$2a$10$V.akdzzHK3QllUjPDxmwuuUoNa4Dl5iADvoOlpyVK/MOqokJbJxPa', 'Empleado', true);

INSERT INTO usuario_roles (usuario_id, rol)
VALUES (2, 'ROLE_EMPLEADO');  -- Asumiendo que es el ID 2


-- Insertar categorías
INSERT INTO categoria (nombre, eliminado)
VALUES
    ('Novela policiaca', false),
    ('Drama', false),
    ('Comedia', false),
    ('Terror', false),
    ('Ciencia ficción', false);


-- Insertar libros
INSERT INTO libro (autor, editorial, eliminado, fecha_publicacion, isbn, titulo, categoria_id)
VALUES
    ('Arthur Conan Doyle', 'Wark Lock', false, '2024-03-15', '978-84-08-25652-6', 'Estudio en escarlata', 1),
    ('Stephen King', 'Plaza & Janés', false, '1977-01-28', '978-0307743657', 'El resplandor', 4),
    ('Agatha Christie', 'HarperCollins', false, '1920-08-01', '978-0062073488', 'El misterioso caso de Styles', 1),
    ('J.K. Rowling', 'Bloomsbury', false, '1997-06-26', '978-0747532699', 'Harry Potter y la piedra filosofal', 2),
    ('Isaac Asimov', 'Gnome Press', false, '1950-07-01', '978-0553293357', 'Fundación', 5),
    ('George Orwell', 'Secker & Warburg', false, '1949-06-08', '978-0451524935', '1984', 5),
    ('Mark Twain', 'American Publishing', false, '1884-12-10', '978-0486280615', 'Las aventuras de Huckleberry Finn', 3),
    ('F. Scott Fitzgerald', 'Charles ScribnerSons', false, '1925-04-10', '978-0743273565', 'El gran Gatsby', 2),
    ('Bram Stoker', 'Archibald Constable', false, '1897-05-26', '978-0141439846', 'Drácula', 4),
    ('Leo Tolstoy', 'The Russian Messenger', false, '1869-01-01', '978-0199232765', 'Guerra y paz', 2);
