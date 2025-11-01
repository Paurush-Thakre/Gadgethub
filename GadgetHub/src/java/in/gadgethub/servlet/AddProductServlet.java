package in.gadgethub.servlet;

import in.gadgethub.dao.impl.ProductDaoImpl;
import in.gadgethub.pojo.ProductPojo;
import java.io.IOException;
import java.io.InputStream;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@MultipartConfig(maxFileSize = 161777215) // Accept large files (~160MB)
public class AddProductServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false); // session null handle
        if (session == null) {
            response.sendRedirect("login.jsp?message=Session expired! Please login again");
            return;
        }

        String userName = (String) session.getAttribute("username");
        String password = (String) session.getAttribute("password");
        String userType = (String) session.getAttribute("userType");

        if (userType == null || !userType.equalsIgnoreCase("admin")) {
            response.sendRedirect("login.jsp?message=Access denied! Please login as admin");
            return;
        }

        if (userName == null || password == null) {
            response.sendRedirect("login.jsp?message=Session expired! Please login again");
            return;
        }

        RequestDispatcher rd = null;
        String status = "Product Registration Failed";

        String prodName = request.getParameter("name");
        String prodType = request.getParameter("type");
        String prodInfo = request.getParameter("info");
        double prodPrice = 0.0;
        int prodQuantity = 0;

        try {
            prodPrice = Double.parseDouble(request.getParameter("price"));
        } catch (NumberFormatException e) {
            status = "Invalid unit price";
            request.setAttribute("message", status);
            rd = request.getRequestDispatcher("addProduct.jsp");
            rd.forward(request, response);
            return;
        }

        try {
            prodQuantity = Integer.parseInt(request.getParameter("quantity"));
        } catch (NumberFormatException e) {
            status = "Invalid quantity";
            request.setAttribute("message", status);
            rd = request.getRequestDispatcher("addProduct.jsp");
            rd.forward(request, response);
            return;
        }

        // Fetching the uploaded image
        Part part = request.getPart("image");
        InputStream img = null;
        if (part != null && part.getSize() > 0) {
            img = part.getInputStream();
        }

        // Create product object and save to DB
        ProductPojo product = new ProductPojo(null, prodName, prodType, prodInfo, prodPrice, prodQuantity, img);
        ProductDaoImpl productDao = new ProductDaoImpl();
        status = productDao.addProduct(product);

        request.setAttribute("message", status);
        rd = request.getRequestDispatcher("addProduct.jsp");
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
        return "Servlet to add product with image (BLOB)";
    }
}
