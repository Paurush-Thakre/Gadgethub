<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ page import="java.util.*, in.gadgethub.pojo.*, in.gadgethub.dao.*, in.gadgethub.dao.impl.*, javax.servlet.*, java.io.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>View Products</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" 
          rel="stylesheet" 
          integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" 
          crossorigin="anonymous">
    <link rel="stylesheet" href="mycss.css">
</head>
<body style="background-color: #E6F9E6;">

<jsp:include page="header.jsp" />

<div class="text-center h3 text-primary m-3">
    <%= request.getAttribute("message") %>
</div>

<!-- Start of Product Items List -->
<div class="container">
    <div class="row text-center">
        <%
            List<ProductPojo> products = (List<ProductPojo>) request.getAttribute("products");
            if (products != null && !products.isEmpty()) {
                for (ProductPojo product : products) {
        %>
        <div class="col-sm-4">
            <div class="card mt-3 mb-3">
                <img src="./ShowImageServlet?prodId=<%= product.getProdId() %>" 
                     alt="Product" 
                     class="card-img-top mt-3" 
                     style="height: 150px; max-width: 100%; object-fit: contain;">
                <div class="card-body">
                    <h5 class="card-title"><%= product.getProdName() %> (<%= product.getProdId() %>)</h5>
                    <p class="card-text"><%= product.getProdInfo() %></p>
                    <p class="card-text fw-bold">Rs <%= product.getProdPrice() %></p>

                    <form method="post">
                        <button type="submit" 
                                formaction="./RemoveProductServlet?prodId=<%= product.getProdId() %>" 
                                class="btn btn-danger mb-2">Remove Product</button>
                        <button type="submit" 
                                formaction="./UpdateProductByIdServlet?prodId=<%= product.getProdId() %>" 
                                class="btn btn-primary mb-2">Update Product</button>
                    </form>
                </div>
            </div>
        </div>
        <%
                } // end for
            } else {
        %>
        <div class="col-12">
            <div class="alert alert-warning text-center mt-3">No Products Available</div>
        </div>
        <%
            }
        %>
    </div>
</div>
<!-- End of Product Items List -->

<jsp:include page="footer.jsp"/>

</body>
</html>
