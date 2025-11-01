package in.gadgethub.Utility;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;

    public class DBUtil{
        private static Connection conn;
        public static void openConnection(String dbUrl,String username,String password){
            
            if(conn == null){
                   try{
                       conn = DriverManager.getConnection(dbUrl,username,password);
                       System.out.println("gadgethub connection opened!");
                   }
                   catch(SQLException ex){
                        System.out.println("problem in openeing the connection");
                        ex.printStackTrace();
                   }
            }
        }
        public static void closeConnection(){
            try{
            if(conn != null){
                conn.close();
                System.out.println("connection closed");   
            }
            }catch(SQLException ex){
                    System.out.println("error in closing the connection");
                    ex.printStackTrace();
                 }
        }
        public static Connection provideConnection(){
            return conn;
        }
        public static void closeResultSet(ResultSet rs){
            if(rs != null){
                try{
                    rs.close();
                }catch(SQLException ex){
                        System.out.println("error in closing statement");
                        ex.printStackTrace();
                }
            }
        }
        public static void closeStatement(Statement st){
                if(st != null){
                    try{
                        st.close();
                    }catch(SQLException ex){
                          System.out.println("error in closing Statement");
                          ex.printStackTrace();
                    }
                }
        }
}