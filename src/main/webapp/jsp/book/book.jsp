<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Book #${book.id}</title>
    <link href="css/bootstrap.min.css" rel="stylesheet" />
    <link rel="shortcut icon" href="images/icons/brand_icon.png" />
    <style>
      body {
        background-image: url(images/background.jpg);
        background-repeat: no-repeat;
        background-position: center center;
        background-attachment: fixed;
        background-size: auto;
      }

      table {
        margin: auto;
      }

      th {
        text-align: center;
        vertical-align: middle;
      }

      td {
        text-align: center;
        vertical-align: middle;
      }

      .box {
        display: flex;
        justify-content: center;
      }

      .box-margin {
        margin-left: 4em;
      }

      .table-position {
        width: 60%;
        margin: auto;
        opacity: 0.8;
      }

      .button-margin {
        margin-top: 4em;
        margin-bottom: 4em;
      }

      .text-font-size {
        font-size: 28px;
      }
    </style>
  </head>
  <body>
    <%@ include file="\jsp\navbar.jsp" %>

    <div class="container text-center my-5">
      <p class="display-4">Book #${book.id}</p>

      <table class="lead text-font-size">
        <thead>
        </thead>
        <tbody>
          <tr>
            <td>Name :</td>
            <td>${book.name}</td>
          </tr>

          <tr>
            <td>ISBN :</td>
            <td>${book.isbn}</td>
          </tr>

          <tr>
            <td>Cover :</td>
            <td>${book.cover}</td>
          </tr>

          <tr>
            <td>Author :</td>
            <td>${book.author}</td>
          </tr>

          <tr>
            <td>Published Year :</td>
            <td>${book.publishedYear}</td>
          </tr>

          <tr>
            <td>Price :</td>
            <td>$${book.price}</td>
          </tr>
        </tbody>
      </table>

      <div class="box">
        <a
          href="controller?command=books"
          class="btn btn-primary btn-lg button-margin"
          >Back to books page</a
        >

        <a
          href="index.jsp"
          class="btn btn-secondary btn-lg button-margin box-margin"
          >Back to mainpage</a
        >
      </div>
    </div>
  </body>
</html>