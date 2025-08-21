CREATE TABLE employees (
                           id SERIAL PRIMARY KEY,
                           name TEXT NOT NULL,
                           dept TEXT NOT NULL,
                           salary INT NOT NULL,
                           hired_at DATE NOT NULL
);