CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    active BOOLEAN DEFAULT TRUE
);
INSERT INTO users (username) VALUES ('Ann'), ('Ben'), ('Carla');
CREATE TABLE accounts (id INT PRIMARY KEY, balance INT);
INSERT INTO accounts VALUES (1, 500), (2, 100);
CREATE TABLE files (id INT PRIMARY KEY, file_data BLOB, document_text TEXT);
CREATE PROCEDURE getUserName(IN wanted INT, OUT found VARCHAR(50))
    SELECT username INTO found FROM users WHERE id = wanted;
