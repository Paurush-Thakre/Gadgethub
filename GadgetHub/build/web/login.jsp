<!doctype html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Login Page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" 
          rel="stylesheet" 
          integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" 
          crossorigin="anonymous">
    <link rel="stylesheet" href="style.css">
  </head>
  <body>
      <jsp:include page="header.jsp" />

      <%
          String loginMessage = request.getParameter("message");
      %>

      <div class="container mt-5 mb-5">
          <div class="row justify-content-center">
              <form action="./LoginServlet" class="col-md-4 myForm" method="post">
                  <div class="text-center mt-3">
                      <h2 class="text-primary">Login Form</h2>
                      <% if (loginMessage != null) { %>
                          <p style="color: crimson;"><%= loginMessage %></p>
                      <% } %>
                  </div>

                  <div class="row mt-3">
                      <div class="col-md-12 form-group">
                          <label for="username">Username</label>
                          <input type="text" name="username" class="form-control" id="username" required>
                      </div>
                  </div>

                  <div class="row mt-3">
                      <div class="col-md-12 form-group">
                          <label for="password">Password</label>
                          <input type="password" name="password" class="form-control" id="password" required>
                      </div>
                  </div>

                  <div class="row mt-3">
                      <div class="col-md-12 form-group">
                          <label for="loginAs">Login As</label>
                          <select name="usertype" id="loginAs" class="form-control" required>
                              <option value="customer">Customer</option>
                              <option value="admin">Admin</option>
                          </select>
                      </div>
                  </div>

                  <div class="row mt-3 mb-3">
                      <div class="col-md-12 text-center">
                          <button type="submit" class="btn btn-primary">Login</button>
                      </div>
                  </div>
              </form>
          </div>
      </div>

      <jsp:include page="footer.jsp" />
  </body>
</html>
