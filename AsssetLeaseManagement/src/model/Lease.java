package model;
import java.util.Date;

public class Lease {
    private int lease_id;
    private int userId;
    private int assetId;
    private Date leaseDate;
    private Date returnDate;

    public int getId() { return lease_id; }
    public void setId(int lease_id) { this.lease_id = lease_id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getAssetId() { return assetId; }
    public void setAssetId(int assetId) { this.assetId = assetId; }

    public Date getLeaseDate() { return leaseDate; }
    public void setLeaseDate(Date leaseDate) { this.leaseDate = leaseDate; }

    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
}