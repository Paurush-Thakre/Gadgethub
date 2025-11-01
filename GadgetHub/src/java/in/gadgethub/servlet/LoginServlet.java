package in.gadgethub.servlet;

import in.gadgethub.dao.impl.UserDaoImpl;
import in.gadgethub.pojo.UserPojo;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String userName=request.getParameter("username");
        String password=request.getParameter("password");
        String userType=request.getParameter("usertype");
        String status="Login denied! Invalid userid or password";
        if(userType.equals("admin")){
            if(userName.equals("admin@gmail.com") && password.equals("admin")){
                RequestDispatcher rd=request.getRequestDispatcher("./AdminViewServlet");
                HttpSession session=request.getSession();
                session.setAttribute("userName", userName);
                session.setAttribute("password", password);
                session.setAttribute("usertype", userType);
                rd.forward(request, response);
            }else{
                 RequestDispatcher rd=request.getRequestDispatcher("login.jsp?message="+status);
                 rd.include(request, response);
            }
        }else if(userType.equals("customer")){
            UserDaoImpl userDao=new UserDaoImpl();
            status=userDao.isValidCredentials(userName, password);
            System.out.println("Status of login is "+status);
            if("login successful".equalsIgnoreCase(status.trim())){
                UserPojo userPojo=userDao.getUserDetails(userName);
                HttpSession session=request.getSession();
                session.setAttribute("userdata",userPojo);
                session.setAttribute("userName", userName);
                session.setAttribute("password", password);
                session.setAttribute("usertype", userType);
                RequestDispatcher rd=request.getRequestDispatcher("./UserHomeServlet");
                rd.forward(request, response);
            }else{
                RequestDispatcher rd=request.getRequestDispatcher("login.jsp?message="+status);
                rd.include(request, response);
            }   
        }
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
}
