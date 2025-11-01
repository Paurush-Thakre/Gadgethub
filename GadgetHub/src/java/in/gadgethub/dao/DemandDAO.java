package in.gadgethub.dao;

import in.gadgethub.pojo.DemandPojo;
import java.util.List;


public interface DemandDAO {
    public Boolean addProduct(DemandPojo demandPojo);

    public Boolean removeProduct(String userId, String prodId);

     public List<DemandPojo>haveDemanded(String prodId);

}