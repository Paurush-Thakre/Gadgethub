package in.gadgethub.Utility;

import java.util.Date;
import java.text.SimpleDateFormat;

public class IDutil {
             public static String generateProdId(){
            Date today = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddhhmmss");
            String ProdId= sdf.format(today);
            ProdId = "T"+ ProdId;
            return ProdId;
        }    
             
             
            public static String generateTransId(){
            Date today = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddhhmmss");
            String transId= sdf.format(today);
            transId = "P"+ transId;
            return transId;
        }
}
