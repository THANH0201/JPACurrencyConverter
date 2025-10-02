-- A statement for dropping the previous version of the database, if it exists.
DROP DATABASE IF EXISTS currencyStoring;

-- A statement for creating the database.
CREATE DATABASE currencyStoring;

-- A statement for dropping the user account appuser, if it EXISTS.
DROP USER IF EXISTS 'appuser'@'localhost' ;

-- A statement for creating the user account appuser.
CREATE user 'appuser'@'localhost' IDENTIFIED BY '123456';

-- Statements for granting the privileges to the user account appuser. 
GRANT CREATE, SELECT, INSERT, UPDATE, DELETE, DROP, ALTER ON currencyStoring.* TO 'appuser'@'localhost';
FLUSH PRIVILEGES;