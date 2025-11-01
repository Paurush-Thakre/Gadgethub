<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="in.gadgethub.dao.impl.*, in.gadgethub.dao.*, in.gadgethub.pojo.*, javax.servlet.ServletOutputStream, java.io.*, java.util.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Cart Details</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" 
      rel="stylesheet" 
      integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" 
      crossorigin="anonymous">
<link rel="stylesheet" href="mycss.css">
</head>
<body style="background-color: #E6F9E6;">

	<jsp:include page="header.jsp" />

	<div class="text-center h3 m-3 text-primary">Cart Items</div>
	<div class="container">

		<table class="table table-hover table-sm">
			<thead>
				<tr>
					<th>Picture</th>
					<th>Products</th>
					<th>Price</th>
					<th>Quantity</th>
					<th>Add</th>
					<th>Remove</th>
					<th>Amount</th>
				</tr>
			</thead>
			<tbody>
				<%
                    String username = (String) request.getAttribute("username");
                    List<CartPojo> cartItems = (List<CartPojo>) request.getAttribute("cartItems");
                    Map<String, Object> productMap = (Map<String, Object>) request.getAttribute("map");
                    double totalAmount = 0.0;

                    for (CartPojo cartItem : cartItems) {
                        String prodId = cartItem.getProdId();
                        int prodQuantity = cartItem.getQuantity();
                        ProductPojo product = (ProductPojo) productMap.get(prodId);
                        double prodPrice = product.getProdPrice();
                        double currentAmount = prodQuantity * prodPrice;
                        totalAmount += currentAmount;

                        if (prodQuantity > 0) {
                %>
				<tr>
					<td>
                        <img src="./ShowImageServlet?pid=<%= product.getProdId() %>" 
                             style="width: 50px; height: 50px;">
                    </td>
					<td><%= product.getProdName() %></td>
					<td><%= prodPrice %></td>
					<td>
                        <form method="post" action="./UpdateToCartServlet">
							<input type="number" name="pqty" value="<%= prodQuantity %>" min="0" style="max-width: 70px;">
                            <input type="hidden" name="pid" value="<%= product.getProdId() %>">
                            <input type="submit" name="update" value="Update" style="max-width: 80px;">
						</form>
                    </td>
					<td>
                        <a href="CartDetailsServlet?add=1&uid=<%= username %>&pid=<%= product.getProdId() %>&avail=<%= product.getProdQuantity() %>&qty=<%= prodQuantity %>">
                            <i class="fa fa-plus"></i>
                        </a>
                    </td>
					<td>
                        <a href="CartDetailsServlet?add=0&uid=<%= username %>&pid=<%= product.getProdId() %>&avail=<%= product.getProdQuantity() %>&qty=<%= prodQuantity %>">
                            <i class="fa fa-minus"></i>
                        </a>
                    </td>
					<td><%= currentAmount %></td>
				</tr>
				<%
                        }
                    } // end for
                %>
				<tr style="background-color: grey; color: white;">
					<td colspan="6" class="text-center">Total Amount to Pay (in Rupees)</td>
					<td><%= totalAmount %></td>
				</tr>
				<%
                    if (totalAmount != 0) {
                %>
				<tr style="background-color: grey; color: white;">
					<td colspan="4"></td>
					<td>
                        <form method="post">
                            <button formaction="UserHomeServlet" class="btn btn-dark">Cancel</button>
                        </form>
                    </td>
					<td colspan="2" class="text-center">
                        <form method="post">
                            <button formaction="payment.jsp?amount=<%= totalAmount %>" class="btn btn-primary">Pay Now</button>
                        </form>
                    </td>
				</tr>
				<%
                    }
                %>
			</tbody>
		</table>
	</div>

	<jsp:include page="footer.jsp" />

</body>
</html>
