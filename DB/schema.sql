
DROP TABLE IF EXISTS book_author CASCADE;
DROP TABLE IF EXISTS book CASCADE;
DROP TABLE IF EXISTS author CASCADE;
DROP TABLE IF EXISTS publication CASCADE;

CREATE TABLE author (
    id INT PRIMARY KEY,
    name TEXT NOT NULL
);

CREATE TABLE publication (
    id INT PRIMARY KEY,
    name TEXT NOT NULL
);

CREATE TABLE book (
    id INT PRIMARY KEY,
    name TEXT NOT NULL,
    publication_id INT REFERENCES publication(id),
    published_on DATE,
    price NUMERIC(10,2),
    pages INT
);

CREATE TABLE book_author (
    book_id INT REFERENCES book(id),
    author_id INT REFERENCES author(id),
    PRIMARY KEY(book_id, author_id)
);
