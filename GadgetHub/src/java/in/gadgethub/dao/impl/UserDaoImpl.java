package in.gadgethub.dao.impl;

import in.gadgethub.Utility.DBUtil;
import in.gadgethub.Utility.MailMessage;
import in.gadgethub.dao.UserDao;
import in.gadgethub.pojo.UserPojo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.mail.MessagingException;

public class UserDaoImpl implements UserDao {
            @Override
            public boolean isRegistered(String emailId){
                       
               PreparedStatement ps = null;
               ResultSet rs = null;
               Connection conn = DBUtil.provideConnection();
               boolean flag = false;
               try{
                   ps = conn.prepareStatement("select * from users where useremail=?");
                   ps.setString(1,emailId);
                   rs = ps.executeQuery();
                   if(rs.next()){
                       flag = true;
                   }
               }
               catch(SQLException ex){
                   System.out.println("error in isRegistered "+ex);
                   ex.printStackTrace();
        }
              DBUtil.closeResultSet(rs);
              DBUtil.closeStatement(ps);
              
              return flag;
    }
            @Override
          public String registerUser(UserPojo user){
              String status = "Registered Failed";
              boolean isUserRegistered = isRegistered(user.getUseremail());
              if(isUserRegistered){
                  status = "Email Already Registered. Try Again";
                  return status;
              }
              Connection conn = DBUtil.provideConnection();
              PreparedStatement ps = null;
              try{
                  ps = conn.prepareStatement("Insert into users values(?,?,?,?,?,?)");
                  ps.setString(1,user.getUseremail());
                  ps.setString(2,user.getUsername());
                  ps.setString(3,user.getMobile());
                  ps.setString(4,user.getAddress());
                  ps.setInt(5,user.getPincode());
                  ps.setString(6,user.getPassword());
                  
                  int count=ps.executeUpdate();
                  if(count == 1){
                      //code to send email
                      status = "Registration successfull";
                      MailMessage.registrationSuccess(user.getUseremail(),user.getUsername());
                      System.out.println("Mail send successfully");
                  }
              } catch(SQLException | MessagingException ex){
                          System.out.println("error in registerUser:"+ex);
                          ex.printStackTrace();
                }
              
                  DBUtil.closeStatement(ps);
                  return status;
          }
          @Override
        public String isValidCredentials(String emailId,String password){
            
            PreparedStatement ps = null;
            ResultSet rs = null;
            Connection conn = DBUtil.provideConnection();
            String status = "Login Denied. Invalid username or password";
            try{ 
            ps = conn.prepareStatement("select 1 from users where useremail=? and Password=?");
            ps.setString(1,emailId);
            ps.setString(2,password);
            rs=ps.executeQuery();
            if(rs.next()){
                status = "login successful";
            }
            }catch(SQLException ex){
                status ="error: "+ex.getMessage();
                System.out.println("error in isValidCredentials"+ex);
                ex.printStackTrace();
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closeStatement(ps);
            return status;
        }
        @Override
        public UserPojo getUserDetails(String emailId){
            UserPojo user = null;
            PreparedStatement ps = null;
            ResultSet rs = null;
            Connection conn = DBUtil.provideConnection();
            try{
              ps = conn.prepareStatement("select * from users where useremail=?");
            ps.setString(1,emailId);
            rs = ps.executeQuery();
           
            if(rs.next()){
                user = new UserPojo();
                user.setUseremail(rs.getString("useremail"));
                user.setUsername(rs.getString("username"));
                user.setMobile(rs.getString("mobile"));
                user.setAddress(rs.getString("address"));
                user.setPincode(rs.getInt("pincode"));
                user.setPassword(rs.getString("password"));
            }
            }catch(SQLException ex){
                    System.out.println("error in getUserDetails"+ex);
                    ex.printStackTrace();
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closeStatement(ps);
            return user;
         } 
            @Override
           public String getUserFirstName(String emailId){
               String fName = null;
            PreparedStatement ps = null;
            ResultSet rs = null;
            Connection conn = DBUtil.provideConnection();
            try{
              ps = conn.prepareStatement("select username from users where useremail=?");
            ps.setString(1,emailId);
            rs = ps.executeQuery();
            if(rs.next()){
                String fullName = rs.getString(1);
                fName = fullName.split(" ")[0];
            }
            }catch(SQLException ex){
                    System.out.println("error in getUserFirstName"+ex);
                    ex.printStackTrace();
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closeStatement(ps);
            return fName;
           }
           
           @Override
         public String getUserAddr(String emailId){
               String address = null;
            PreparedStatement ps = null;
            ResultSet rs = null;
            Connection conn = DBUtil.provideConnection();
            try{
              ps = conn.prepareStatement("select address from users where useremail=?");
            ps.setString(1,emailId);
            rs = ps.executeQuery();
            if(rs.next()){
                address = rs.getString(1);
            }
            }catch(SQLException ex){
                    System.out.println("error in getUserAddr"+ex);
                    ex.printStackTrace();
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closeStatement(ps);
            return address;
           }
}
