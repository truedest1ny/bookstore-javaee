package com.kozel.bookstore.data.dao.impl;

import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.entity.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {

    private static final String ADD_BOOK_SQL =
            "INSERT INTO books (name, isbn, cover, author, published_year, price) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String GET_ID_ADD_SQL =
            "SELECT id FROM books WHERE isbn = ?";
    private static final String GET_ALL_SQL_SHORT =
            "SELECT id, name, author, published_year FROM books";
    private static final String GET_ALL_SQL =
            "SELECT id, name, isbn, cover, author, published_year, price FROM books";

    private static final String GET_BY_ID_SQL =
            "SELECT id, name, isbn, cover, author, published_year, price FROM books WHERE id = ?";

    private static final String GET_BY_ISBN_SQL =
            "SELECT id, name, isbn, cover, author, published_year, price FROM books WHERE isbn = ?";
    private static final String GET_BY_AUTHOR_SQL =
            "SELECT id, name, isbn, cover, author, published_year, price FROM books WHERE author = ?";

    private static final String UPDATE_SQL =
            "UPDATE books SET name = ?, isbn = ?, cover = ?, author = ?, published_year = ?, price = ? WHERE id = ?";
    private static final String DELETE_BY_ID_SQL =
            "DELETE FROM books WHERE id = ?";

    private static final String COUNT_ALL_SQL =
            "SELECT COUNT (id) FROM books";
    private static final String SELECT_RESULTSET_SQL =
            "SELECT id, name, isbn, cover, author, published_year, price FROM books";

    private final DataSource dataSource;

    public BookDaoImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Long addBook(Book book) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(ADD_BOOK_SQL);

                statement.setString(1, book.getName());
                statement.setString(2, book.getIsbn());
                statement.setString(3, book.getCover().toString());
                statement.setString(4, book.getAuthor());
                statement.setInt(5, book.getPublishedYear());
                statement.setBigDecimal(6, book.getPrice());
                statement.executeUpdate();

            statement = connection.prepareStatement(GET_ID_ADD_SQL);


                statement.setString(1, book.getIsbn());
                ResultSet resultSet = statement.executeQuery();

                if (resultSet.next())
                {
                    book.setId(resultSet.getLong("id"));
                    return book.getId();
                }
                return null;
            }

         catch (SQLException exception){
            throw new RuntimeException(exception);
        }
    }

    @Override
    public List<Book> getAll() {

        List<Book> books = new ArrayList<>();

        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();


            ResultSet resultSet = statement.executeQuery(GET_ALL_SQL);

            while (resultSet.next())
            {
                Book book = process(resultSet);
                books.add(book);
            }


        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }

        return books;
    }

    public List<Book> GetBookShort() {

        List<Book> books = new ArrayList<>();

        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();


            ResultSet resultSet = statement.executeQuery(GET_ALL_SQL_SHORT);

            while (resultSet.next())
            {
                Book book = new Book();

                book.setId(resultSet.getLong("id"));
                book.setName(resultSet.getString("name"));
                book.setAuthor(resultSet.getString("author"));
                book.setPublishedYear(resultSet.getInt("published_year"));

                books.add(book);
            }


        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }

        return books;
    }

    @Override
    public Book getById(Long id) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(GET_BY_ID_SQL);
            statement.setLong(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next())
            {
                return process(resultSet);
            }
            return null;
        } catch (SQLException exception){
            throw new RuntimeException(exception);
         }
    }

    @Override
    public Book getByIsbn(String isbn) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(GET_BY_ISBN_SQL);
            statement.setString(1, isbn);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next())
            {
                return process(resultSet);
            }
            return null;
        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }

    }

    @Override
    public List<Book> findByAuthor(String author) {

        List<Book> books = new ArrayList<>();

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(GET_BY_AUTHOR_SQL);
            statement.setString(1, author);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next())
            {
                Book book = process(resultSet);
                books.add(book);
            }

        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }
        return books;
    }

    @Override
    public Book update(Book book) {

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(UPDATE_SQL);

            statement.setString(1, book.getName());
            statement.setString(2, book.getIsbn());
            statement.setString(3, book.getCover().toString());
            statement.setString(4, book.getAuthor());
            statement.setInt(5, book.getPublishedYear());
            statement.setBigDecimal(6, book.getPrice());
            statement.setLong(7, book.getId());

        if (statement.executeUpdate() > 0)
        {
            return book;
        }
            return null;

        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }
    }

    @Override
    public boolean deleteById(Long id) {

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(DELETE_BY_ID_SQL);

            statement.setLong(1, id);

            return (statement.executeUpdate() > 0);

        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }
    }

    @Override
    public long countAll() {
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(COUNT_ALL_SQL);

            if (resultSet.next())
            {
               return resultSet.getLong(1);
            }

            return 0;

        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }

    }

    @Override
    public boolean updateRS(Book book) {

        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);

            ResultSet resultSet = statement.executeQuery(SELECT_RESULTSET_SQL);

            boolean checker = false;

          while (resultSet.next())
          {
              if (resultSet.getLong("id") == book.getId())
              {
                  resultSet.updateString("name", book.getName());
                  resultSet.updateString("isbn", book.getIsbn());
                  resultSet.updateString("cover", book.getCover().toString());
                  resultSet.updateString("author", book.getAuthor());
                  resultSet.updateInt("published_year", book.getPublishedYear());
                  resultSet.updateBigDecimal("price", book.getPrice());
                  resultSet.updateRow();

                  checker = true;

                  break;
              }
          }
            return checker;

        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }

    }



    @Override
    public void createRS(Book book) {
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);

            ResultSet resultSet = statement.executeQuery(SELECT_RESULTSET_SQL);

                    resultSet.moveToInsertRow();

                    resultSet.updateString("name", book.getName());
                    resultSet.updateString("isbn", book.getIsbn());
                    resultSet.updateString("cover", book.getCover().toString());
                    resultSet.updateString("author", book.getAuthor());
                    resultSet.updateInt("published_year", book.getPublishedYear());
                    resultSet.updateBigDecimal("price", book.getPrice());
                    resultSet.insertRow();
                    resultSet.moveToCurrentRow();

            }

        catch (SQLException exception){
            throw new RuntimeException(exception);
        }

    }
    @Override
    public void printTableInfo() {
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(SELECT_RESULTSET_SQL);
            ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
            resultSet.next();

                for (int i = 0; i < resultSetMetaData.getColumnCount(); i++) {
                    System.out.println("\tColumn Name: '" + resultSetMetaData.getColumnLabel (i + 1) + "', \t \t \t" +
                            "\tColumn Size: " + resultSetMetaData.getColumnDisplaySize (i + 1) + ", " +
                            "\tData Type: '" + resultSetMetaData.getColumnTypeName (i + 1) + "', " +
                            "\tAllows NULL: " + isNullable(resultSetMetaData.isNullable (i + 1)));

            }

        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }

    }

    private Book process (ResultSet resultSet) throws SQLException{
        Book book = new Book();
        book.setId(resultSet.getLong("id"));
        book.setName(resultSet.getString("name"));
        book.setIsbn(resultSet.getString("isbn"));
        book.setCover(Book.Cover.valueOf(resultSet.getString("cover")));
        book.setAuthor(resultSet.getString("author"));
        book.setPublishedYear(resultSet.getInt("published_year"));
        book.setPrice(resultSet.getBigDecimal("price"));
        return book;
    }


    private String isNullable(int isNull) {
        if (isNull == 0) {
            return "no";
        }
        else if (isNull == 1) {
            return "yes";
        }
       return "unknown";
    }


}
