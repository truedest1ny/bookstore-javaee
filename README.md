# Hometask #1 (Data Access Object)

### Launch instructions

You must have a **database**, that meets  the following *criteria*:

- The connection is made using the protocol `jdbc:postgresql` and port ***5432***;
- Database name: `bookstore_bh`;
- Login : `postgres`, password: `root`.

### Application description

There is a [data class](src/com/kozel/bookstore/data/entity/Book.java) `Book` used in application, which contains following fields:

- (required) *Long* field `id`;
- (required) *String* field `name`;
- *String* field `isbn`;
- *Enum* field `cover`;
- (required) *String* field `author`;
- (required) *Integer* field `published_year`;
- *BigDecimal* field `price`.

There is also an [interface](src/com/kozel/bookstore/data/dao/BookDao.java) `BookDao` that interacts with the database and includes CRUD and some other methods:

- `Long addBook(Book book)` that adds a book to a database;
- `Book getById(Long id)` that finds a book by its *id* in a database;
- `Book getByIsbn(String isbn)` that finds a book by its *isbn* in a database;
- `List<Book> findByAuthor(String author)` that finds a **group of books** by their *author* in a database;
- `Book update(Book book)` that updates a selected book in a database;
- `boolean deleteById (Long id)` that deletes a book from a database;
- `long countAll()` that counts number of books in a database;
- `boolean updateRS(Book book)` that updates a selected book in a database using ***ResultSet*** methods;
- `void createRS(Book book)` that adds a book to a database using ***ResultSet*** methods;
- `void printTableInfo()` that displays information of a database table ***books***;

[Class](src/com/kozel/bookstore/data/dao/impl/BookDaoImpl.java) `BookDaoImpl` implements interface `BookDao` and carries out the methods described above.

[Class](src/com/kozel/bookstore/Main.java) `Main` releases the logic of user interaction via command line, where user can input some commands `(ADD, GET, DELETE, EXIT)` for working with data about books.