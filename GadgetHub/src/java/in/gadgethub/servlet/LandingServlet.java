package in.gadgethub.servlet;

import in.gadgethub.dao.impl.CartDAOImpl;
import in.gadgethub.dao.impl.ProductDaoImpl;
import in.gadgethub.pojo.ProductPojo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LandingServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        String userName = (session != null) ? (String) session.getAttribute("username") : null;
        String userType = (session != null) ? (String) session.getAttribute("userType") : null;

        String searchTerm = request.getParameter("search");
        String productType = request.getParameter("type");

        ProductDaoImpl productDao = new ProductDaoImpl();
        CartDAOImpl cartDao = new CartDAOImpl();

        String message = "All Products";
        List<ProductPojo> productList = new ArrayList<>();

        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            productList = productDao.searchAllProducts(searchTerm);
            message = "Showing results for '" + searchTerm + "'";
        } else if (productType != null && !productType.trim().isEmpty()) {
            productList = productDao.getAllProductsByType(productType);
            message = "Showing results for '" + productType + "'";
        } else {
            productList = productDao.getAllProducts();
        }

        if (productList.isEmpty()) {
            productList = productDao.getAllProducts();
            message = "No items found for '" + ((searchTerm != null) ? searchTerm : productType) + "'";
        }

        Map<String, Integer> cartMap = new HashMap<>();
        if (userName != null) {
            for (ProductPojo product : productList) {
                int cartQty = cartDao.getCartItemCount(userName, product.getProdId());
                cartMap.put(product.getProdId(), cartQty);
            }
        }

        request.setAttribute("userName", userName);
        request.setAttribute("message", message);
        request.setAttribute("products", productList);
        request.setAttribute("cartMap", cartMap);

        RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "LandingServlet to display products with optional search and type filters";
    }
}
