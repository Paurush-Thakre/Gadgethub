<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*, in.gadgethub.pojo.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>Product Listing</title>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" />
    <link rel="stylesheet" href="mycss.css" />
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css" />
</head>
<body style="background-color: #e6f9e6">

    <!-- Include Header -->
    <jsp:include page="header.jsp" />

    <%
        String message = (String) request.getAttribute("message");
        if(message != null && !message.isEmpty()){
    %>
        <div class="text-center m-3 text-primary h3"><%= message %></div>
    <%
        }
        List<ProductPojo> products = (List<ProductPojo>) request.getAttribute("products");
        Map<String, Object> map = (Map<String, Object>) request.getAttribute("map");
        String userName = (String) session.getAttribute("userName");
    %>

    <!-- Start of Product Items List -->
    <div class="container">
        <div class="row text-center">
            <%
                if(products != null && !products.isEmpty()){
                    for(ProductPojo product : products){
                        int cartQty = 0;
                        if(map != null && map.get(product.getProdId()) != null){
                            cartQty = (Integer) map.get(product.getProdId());
                        }
                        String description = product.getProdInfo();
                        if(description.length() > 100){
                            description = description.substring(0, 100);
                        }
            %>
                <div class="col-sm-4">
                    <div class="thumbnail mt-3 mb-3">
                        <img src="./ShowImageServlet?pid=<%= product.getProdId() %>" 
                             alt="Product" style="height: 150px; max-width: 180px;" class="mt-3" />
                        <p class="productname"><%= product.getProdName() %></p>
                        <p class="productinfo"><%= description %>...</p>
                        <p class="price">Rs <%= product.getProdPrice() %></p>

                        <form method="post">
                            <%
                                if(cartQty == 0){
                            %>
                                <button type="submit" 
                                        formaction="./AddToCartServlet?uid=<%= userName %>&pid=<%= product.getProdId() %>&pqty=1" 
                                        class="btn btn-warning">Add to Cart</button>
                                &nbsp;&nbsp;&nbsp;
                                <button type="submit" 
                                        formaction="./AddToCartServlet?uid=<%= userName %>&pid=<%= product.getProdId() %>&pqty=1" 
                                        class="btn btn-primary">Buy Now</button>
                            <%
                                } else {
                            %>
                                <button type="submit" 
                                        formaction="./AddToCartServlet?uid=<%= userName %>&pid=<%= product.getProdId() %>&pqty=0" 
                                        class="btn btn-danger">Remove From Cart</button>
                                &nbsp;&nbsp;&nbsp;
                                <button type="submit" 
                                        formaction="cartDetails.jsp" 
                                        class="btn btn-success">Checkout</button>
                            <%
                                }
                            %>
                        </form>
                        <br/>
                    </div>
                </div>
            <%
                    } // end for
                } else {
            %>
                <div class="col-12">
                    <p class="text-center text-danger h4 mt-3">No products available!</p>
                </div>
            <%
                }
            %>
        </div>
    </div>
    <!-- End of Product Items List -->

    <!-- Include Footer -->
    <jsp:include page="footer.jsp" />

</body>
</html>
