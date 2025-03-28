<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Not Found!</title>
    <link href="css/bootstrap.min.css" rel="stylesheet" />
    <style>
      body {
        background-image: url(images/background.jpg);
        background-repeat: no-repeat;
        background-position: center center;
        background-attachment: fixed;
        background-size: auto;
      }

      .button-margin {
        margin-top: 4em;
      }

      .text-margin {
        margin-bottom: 1ex;
      }
    </style>
  </head>
  <body>
    <div class="container text-center my-5">
      <p class="display-1 text-margin">Error 404...</p>
      <p class="display-6">
        Requested resource with ID ${user.id} was not found. Adjust your
        request.
      </p>
      <a href="index.jsp" class="btn btn-outline-primary btn-lg button-margin"
        >Back to mainpage</a
      >
    </div>
  </body>
</html>