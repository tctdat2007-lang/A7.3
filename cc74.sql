DROP DATABASE IF EXISTS currency_converter_74;

CREATE DATABASE currency_converter_74;

GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, DROP, ALTER
ON currency_converter_74.*
TO 'appuser'@'localhost';

FLUSH PRIVILEGES;