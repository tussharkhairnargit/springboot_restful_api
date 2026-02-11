-- CREATE SCHEMA bookstore;

-- =============================
-- DROP TABLES (safe reset)
-- =============================
--DROP TABLE IF EXISTS bookstore.author CASCADE;
--DROP TABLE IF EXISTS bookstore.publication CASCADE;
--DROP TABLE IF EXISTS bookstore.book_author CASCADE;
--DROP TABLE IF EXISTS bookstore.book CASCADE;

-- =============================
-- AUTHOR
-- =============================
CREATE TABLE author (
    id INT PRIMARY KEY,
    name TEXT NOT NULL
);

-- =============================
-- PUBLICATION
-- =============================
create table bookstore.publication( 
	id INT primary key,
	name TEXT not null	
)

-- =============================
-- BOOK
-- =============================
create table bookstore.book(
	id INT primary key,
	name Text not null,
	publication_id INT,
	published_on DATE, 
	price NUMERIC(10,2),
	page INT,	
	
	constraint fk_publication foreign key (publication_id) references publication(id)
);

-- =============================
-- BOOK ↔ AUTHOR (many-to-many)
-- =============================

create table bookstore.book_author(
book_id INT,
author_id INT,


PRIMARY KEY (book_id, author_id),

constraint fk_book 
	foreign key (book_id)
	references book(id)
	on delete cascade,

constraint fk_author
	foreign key( author_id)
	references author(id)
	on delete cascade
);



-- =============================
-- INDEXES (performance)
-- =============================
CREATE INDEX idx_book_name ON book(name);
CREATE INDEX idx_book_pub ON book(publication_id);
CREATE INDEX idx_book_author ON book_author(author_id);
