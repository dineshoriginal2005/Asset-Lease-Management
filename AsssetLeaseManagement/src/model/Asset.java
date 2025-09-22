package model;
import java.time.LocalDate;

public class Asset {
    private int asset_id;
    private String name;
    private String type;
    private String status;
    private double price;
    private LocalDate purchaseDate;

    public int getId() { return asset_id; }
    public void setId(int asset_id) { this.asset_id = asset_id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
}