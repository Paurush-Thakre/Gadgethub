package in.gadgethub.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import in.gadgethub.dao.impl.OrderDAOImpl;
import in.gadgethub.dao.impl.TransactionDAOImpl;
import in.gadgethub.dao.impl.UserDaoImpl;
import in.gadgethub.pojo.OrderPojo;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class ShippedItemServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ShippedItemServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
                HttpSession session=request.getSession();
                String userName=(String)session.getAttribute("username");
                String password=(String)session.getAttribute("password");
                String userType=(String)session.getAttribute("usertype");
                if(userType==null || !userType.equalsIgnoreCase("admin")){
                    response.sendRedirect("login.jsp?message=Access Denied! Please Login as Admin");
                    return;
                }else if(userName==null || password==null){
                    response.sendRedirect("login.jsp?message=Session Expired! Please Login Again");
                    return;
                }
                String userId=request.getParameter("userid");
                String orderId=request.getParameter("orderid");
                String amount=request.getParameter("amount");
                String prodId=request.getParameter("prodid");
                OrderDAOImpl orderdao=new OrderDAOImpl();
                TransactionDAOImpl transactiondao=new TransactionDAOImpl();
                UserDaoImpl userdao=new UserDaoImpl();
                orderdao.shipNow(orderId, prodId);
                List<OrderPojo> orders=orderdao.getAllOrders();
                //System.out.println(orders+"dhgfj");
                Map<String, String> user_Id = new HashMap<>();
                Map<String, String> user_Address = new HashMap<>();
                for(OrderPojo order:orders){
                    String userid=transactiondao.getUserId(order.getOrderId());
                    String address=userdao.getUserAddr(userid);
                    user_Id.put(order.getOrderId(),userid);
                    user_Address.put(userid,address);
                    //System.out.println(address);
                }   
                
                
                //System.out.println(orderid.getOrderId());
                RequestDispatcher rd=request.getRequestDispatcher("shippedItems.jsp");
                request.setAttribute("user_Id", user_Id);
                request.setAttribute("user_address", user_Address);
                request.setAttribute("orders", orders);
                rd.forward(request, response);
                
                
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>


}
