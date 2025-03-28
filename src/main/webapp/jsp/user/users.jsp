<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Users</title>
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

      th {
        text-align: center;
        vertical-align: middle;
      }

      td {
        text-align: center;
        vertical-align: middle;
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
    </style>
  </head>
  <body>
    <%@ include file="\jsp\navbar.jsp" %>

    <div class="container text-center my-5">
      <p class="display-4">Users list</p>
      <p class="lead">The catalog includes a list of users.</p>
    </div>

    <table class="table table-position">
      <thead class="table-light">
        <tr>
          <th>#</th>
          <th>E-mail</th>
          <th>Login</th>
          <th>Role</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach items="${users}" var="user" varStatus="counter">
          <tr>
            <td>
              <a href="controller?command=user&id=${user.id}">${user.id}</a>
            </td>
            <td>${user.email}</td>
            <td>${user.login}</td>
            <td>${user.role}</td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
    <div class="container text-center my-5">
      <a href="index.jsp" class="btn btn-secondary btn-lg button-margin"
        >Back to mainpage</a
      >
    </div>
  </body>
</html>