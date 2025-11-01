<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="in.gadgethub.dao.impl.*, in.gadgethub.dao.*, in.gadgethub.pojo.*, javax.servlet.ServletOutputStream, java.io.*, java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" 
      rel="stylesheet" 
      integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" 
      crossorigin="anonymous">
<link rel="stylesheet" href="mycss.css">
<title>Stock Products</title>
</head>
<body style="background-color: #E6F9E6;">

	<jsp:include page="header.jsp" />

	<div class="text-center text-primary h3 m-3">Stock Products</div>

	<div class="container-fluid">
		<div class="table-responsive">
			<table class="table table-hover table-sm">
				<thead>
					<tr>
						<th>Image</th>
						<th>ProductId</th>
						<th>Name</th>
						<th>Type</th>
						<th>Price</th>
						<th>Sold Qty</th>
						<th>Stock Qty</th>
						<th colspan="2" class="text-center">Actions</th>
					</tr>
				</thead>
				<tbody>
					<%
                        List<ProductPojo> productList = (List<ProductPojo>) request.getAttribute("products");
                        OrderDao orderDao = new OrderDAOImpl();
                        for (ProductPojo product : productList) {
                    %>
					<tr>
						<td>
							<img src="./ShowImageServlet?pid=<%= product.getProdId() %>" 
                                 style="width: 50px; height: 50px;">
						</td>
						<td>
							<a href="./updateProduct.jsp?prodid=<%= product.getProdId() %>">
                                <%= product.getProdId() %>
                            </a>
						</td>
						<%
                            String productName = product.getProdName();
                            productName = productName.substring(0, Math.min(productName.length(), 25));
                        %>
						<td><%= productName %></td>
						<td><%= product.getProdType().toUpperCase() %></td>
						<td><%= product.getProdPrice() %></td>
						<td><%= orderDao.getSoldQuantity(product.getProdId()) %></td>
						<td><%= product.getProdQuantity() %></td>
						<td>
							<form method="post">
								<button type="submit" 
                                        formaction="./UpdateProductByIdServlet?prodid=<%= product.getProdId() %>" 
                                        class="btn btn-primary">
                                    Update
                                </button>
							</form>
						</td>
						<td>
							<form method="post">
								<button type="submit" 
                                        formaction="./RemoveProductServlet?prodid=<%= product.getProdId() %>" 
                                        class="btn btn-danger">
                                    Remove
                                </button>
							</form>
						</td>
					</tr>
					<%
                        } // end for
                        if (productList.isEmpty()) {
                    %>
					<tr style="background-color: grey; color: white;">
						<td colspan="9" class="text-center">No Items Available</td>
					</tr>
					<%
                        }
                    %>
				</tbody>
			</table>
		</div>
	</div>

	<jsp:include page="footer.jsp" />
</body>
</html>
