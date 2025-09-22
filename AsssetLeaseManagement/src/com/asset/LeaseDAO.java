package com.asset;

import java.sql.*;
import java.util.*;
import model.Lease;
import com.asset.DBconnection;
import com.asset.AssetDAO;

public class LeaseDAO {

    // Insert new lease and update asset status
    public void addLease(Lease lease) {
        String insertSql = "INSERT INTO lease (user_id, asset_id, Start_date, End_date) VALUES (?, ?, ?, ?)";
        String updateAssetSql = "UPDATE asset SET Status = 'Leased' WHERE asset_id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(insertSql);
             PreparedStatement ps2 = con.prepareStatement(updateAssetSql)) {

            ps.setInt(1, lease.getUserId());
            ps.setInt(2, lease.getAssetId());
            ps.setDate(3, new java.sql.Date(lease.getLeaseDate().getTime()));
            ps.setDate(4, new java.sql.Date(lease.getReturnDate().getTime()));
            ps.executeUpdate();

            ps2.setInt(1, lease.getAssetId());
            ps2.executeUpdate();

            System.out.println("Lease added and asset status updated successfully!");

        } catch (Exception e) {
            System.err.println("Error in addLease: " + e.getMessage());
        }
    }

    // Fetch all leases
    public List<Lease> getAllLeases() {
        List<Lease> leases = new ArrayList<>();
        String sql = "SELECT * FROM lease";

        try (Connection con = DBconnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Lease lease = new Lease();
                lease.setId(rs.getInt("lease_id"));
                lease.setUserId(rs.getInt("user_id"));
                lease.setAssetId(rs.getInt("asset_id"));
                lease.setLeaseDate(rs.getDate("Start_date"));
                lease.setReturnDate(rs.getDate("End_date"));
                leases.add(lease);
            }

        } catch (Exception e) {
            System.err.println("Error in getAllLeases: " + e.getMessage());
        }
        return leases;
    }

    // Fetch leases by user ID
    public List<Lease> getLeasesByUser(int userId) {
        List<Lease> leases = new ArrayList<>();
        String sql = "SELECT * FROM lease WHERE user_id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Lease lease = new Lease();
                lease.setId(rs.getInt("lease_id"));
                lease.setUserId(rs.getInt("user_id"));
                lease.setAssetId(rs.getInt("asset_id"));
                lease.setLeaseDate(rs.getDate("Start_date"));
                lease.setReturnDate(rs.getDate("End_date"));
                leases.add(lease);
            }

        } catch (Exception e) {
            System.err.println("Error in getLeasesByUser: " + e.getMessage());
        }
        return leases;
    }

    // Update return date
    public void updateReturnDate(int leaseId, java.util.Date returnDate) {
        String sql = "UPDATE lease SET End_date = ? WHERE lease_id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(returnDate.getTime()));
            ps.setInt(2, leaseId);
            ps.executeUpdate();

            System.out.println("Lease return date updated successfully!");

        } catch (Exception e) {
            System.err.println("Error in updateReturnDate: " + e.getMessage());
        }
    }

    // Optional: Delete lease and mark asset as available
    public boolean deleteLease(int leaseId, int assetId) {
        String deleteSql = "DELETE FROM lease WHERE lease_id = ?";
        String updateAssetSql = "UPDATE asset SET Status = 'Available' WHERE asset_id = ?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
             PreparedStatement updateStmt = conn.prepareStatement(updateAssetSql)) {

            // Delete the lease
            deleteStmt.setInt(1, leaseId);
            int leaseDeleted = deleteStmt.executeUpdate();

            // Update asset status
            updateStmt.setInt(1, assetId);
            int assetUpdated = updateStmt.executeUpdate();

            return leaseDeleted > 0 && assetUpdated > 0;

        } catch (Exception e) {
            System.err.println("Error in deleteLease: " + e.getMessage());
        }
        return false;
    }
}