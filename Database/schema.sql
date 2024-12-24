
CREATE TABLE IF NOT EXISTS covers (

    id BIGSERIAL PRIMARY KEY,
    enum_value VARCHAR(63)

);


CREATE TABLE IF NOT EXISTS books (

	id BIGSERIAL PRIMARY KEY,
	name VARCHAR(255) NOT NULL,
	isbn VARCHAR(31),
	cover_id BIGINT NOT NULL REFERENCES covers,
	author VARCHAR (255),
	published_year INT,
	price DECIMAL(15,2)

);



