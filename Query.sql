DROP DATABASE IF EXISTS currency_converter;

CREATE DATABASE currency_converter;

USE currency_converter;

CREATE TABLE currency (
    id INT NOT NULL AUTO_INCREMENT,
    abbreviation VARCHAR(10) NOT NULL,
    name VARCHAR(100) NOT NULL,
    conversion_rate DOUBLE NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO currency (
    abbreviation,
    name,
    conversion_rate
)
VALUES
    ('USD', 'US Dollar', 1.00),
    ('EUR', 'Euro', 0.92),
    ('GBP', 'British Pound', 0.79),
    ('JPY', 'Japanese Yen', 157.00);

SELECT * FROM currency;