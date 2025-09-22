package com.asset;
import java.sql.*;
import java.util.*;
import model.Asset;

public class AssetDAO {
    public boolean addAsset(Asset asset) {
        String sql = "INSERT INTO asset (Asset_name, Asset_type, Purchase_Date, cost, Status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, asset.getName());
            stmt.setString(2, asset.getType());
            stmt.setDate(3, java.sql.Date.valueOf(asset.getPurchaseDate()));
            stmt.setDouble(4, asset.getPrice());
            stmt.setString(5, asset.getStatus());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error in addAsset: " + e.getMessage());
        }
        return false;
    }
    
    public List<Asset> getAvailableAssets() {
        List<Asset> assets = new ArrayList<>();
        String sql = "SELECT * FROM asset WHERE Status = 'Available'";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Asset asset = new Asset();
                asset.setId(rs.getInt("asset_id"));
                asset.setName(rs.getString("Asset_name"));
                asset.setType(rs.getString("Asset_type"));
                asset.setStatus(rs.getString("Status"));
                asset.setPrice(rs.getDouble("cost"));
                asset.setPurchaseDate(rs.getDate("Purchase_Date").toLocalDate());
                assets.add(asset);
            }
        } catch (Exception e) {
            System.err.println("Error in getAvailableAssets: " + e.getMessage());
        }
        return assets;
    }
    public List<Asset> getAllAssets() {
        List<Asset> assets = new ArrayList<>();
        String sql = "SELECT * FROM asset";
        try (Connection conn = DBconnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Asset asset = new Asset();
                asset.setId(rs.getInt("asset_id"));
                asset.setName(rs.getString("Asset_name"));
                asset.setType(rs.getString("Asset_type"));
                asset.setStatus(rs.getString("Status"));
                asset.setPrice(rs.getDouble("cost"));
                asset.setPurchaseDate(rs.getDate("Purchase_Date").toLocalDate());
                assets.add(asset);
            }
        } catch (Exception e) {
            System.err.println("Error in getAllAssets: " + e.getMessage());
        }
        return assets;
    }

    public Asset getAssetById(int assetId) {
        String sql = "SELECT * FROM asset WHERE asset_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, assetId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Asset asset = new Asset();
                asset.setId(rs.getInt("asset_id"));
                asset.setName(rs.getString("Asset_name"));
                asset.setType(rs.getString("Asset_type"));
                asset.setStatus(rs.getString("Status"));
                asset.setPrice(rs.getDouble("cost"));
                asset.setPurchaseDate(rs.getDate("Purchase_Date").toLocalDate());
                return asset;
            }
        } catch (Exception e) {
            System.err.println("Error in getAssetById: " + e.getMessage());
        }
        return null;
    }
    public boolean updateAsset(Asset asset) {
        String sql = "UPDATE asset SET Asset_name = ?, Asset_type = ?, cost = ?, Status = ? WHERE asset_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, asset.getName());
            stmt.setString(2, asset.getType());
            stmt.setDouble(3, asset.getPrice());
            stmt.setString(4, asset.getStatus());
            stmt.setInt(5, asset.getId());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error in updateAsset: " + e.getMessage());
        }
        return false;
    }
    public boolean updateAssetStatus(int assetId, String status) {
        String sql = "UPDATE asset SET Status = ? WHERE asset_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, assetId);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error in updateAssetStatus: " + e.getMessage());
        }
        return false;
    }

    
    public boolean deleteAsset(int assetId) {
        String sql = "DELETE FROM asset WHERE asset_id = ?";
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, assetId);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error in deleteAsset: " + e.getMessage());
        }
        return false;
    }


    
}