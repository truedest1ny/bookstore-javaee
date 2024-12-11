CREATE TABLE books (

	id BIGSERIAL PRIMARY KEY,
	name VARCHAR(255) NOT NULL,
	isbn VARCHAR(31),
	cover VARCHAR(255),
	author VARCHAR (255),
	published_year INT,
	price DECIMAL(15,2)

);

INSERT INTO books (name, isbn, cover, author, published_year, price) VALUES

	('Best practice of SQL', '9781212326534', 'SOFT', 'Alex Rynkov', 2018, 10.06),
	('Naked Space', '9781212388512', 'SPECIAL', 'Steven Hawking', 2008, 39.99),
	('The Goat', '9783454327554', 'HARD', 'Dean Cun', 2022, 44.55),
	('The best girlfriend', '9781332336537', 'SPECIAL', 'Alex Revva', 2011, 199.99),
	('Don Quixote', '9781732344511', 'SOFT', 'Miguel de Cervantes', 2015, 40.02),
	('Alice Adventures in Wonderland', '9781213216516', 'SPECIAL', 'Lewis Carroll', 2016, 52.12),
	('The Adventures of Huckleberry Finn', '9784554327311', 'HARD', 'Mark Twain', 2012, 79.99),
	('The Adventures of Tom Sawyerd', '9781332785321', 'SPECIAL', 'Mark Twain', 2004, 169.99),
	('Pride and Prejudice', '9781778731211', 'HARD', 'Jane Austen', 2013, 12.16),
	('Wuthering Heights', '9781232452387', 'HARD', 'Emily Bronte', 1989, 7.99),
	('Jane Eyre', '9787855663312', 'SPECIAL', 'Charlotte Bronte', 2007, 12.14),
	('Don Quixote', '9781732344511', 'SOFT', 'Miguel de Cervantes', 2015, 40.02),
	('Moby Dick', '9781213561795', 'HARD', 'Herman Melville', 2014, 13.13),
	('The Scarlet Letter', '97845642316', 'HARD', 'Nathaniel Hawthorne', 2010, 23.56),
	('Gulliver Travels', '9781364327811', 'SPECIAL', 'Jonathan Swift', 1999, 78.11),
	('The Pilgrim Progress', '9781732451222', 'HARD', 'John Bunyan', 2000, 41.00),
	('A Christmas Carol', '9781213256452', 'SPECIAL', 'Charles Dickens', 2024, 67.76),
	('David Copperfield', '9784555633311', 'SOFT', 'Charles Dickens', 2010, 123.00),
	('A Tale of Two Cities', '9781332745888', 'SPECIAL', 'Charles Dickens', 1996, 71.12),
	('Treasure Island', '9784523996556', 'SOFT', 'Robert Louis Stevenson', 2012, 34.56)