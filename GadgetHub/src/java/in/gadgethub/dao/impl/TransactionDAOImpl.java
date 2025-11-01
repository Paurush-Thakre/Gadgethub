package in.gadgethub.dao.impl;

import in.gadgethub.Utility.DBUtil;
import in.gadgethub.dao.TransactionDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAOImpl implements TransactionDAO {
        
    public String getUserId(String transId){    
        String userId = "";
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            ps = conn.prepareStatement("select useremail from Transactions where transid=?");
            ps.setString(1, transId);
            rs = ps.executeQuery();
            if(rs.next()){
                userId = rs.getString(1);
            }
        }catch(SQLException ex){
            System.out.println("error in TransactionDAOImpl"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return userId;
    }
}
