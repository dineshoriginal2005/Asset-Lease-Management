package com.asset;
import java.util.*;
import java.time.LocalDate;
import java.sql.Date;
import com.asset.UserDAO;
import com.asset.AssetDAO;
import com.asset.LeaseDAO;
import model.User;
import model.Asset;
import model.Lease;

public class MainApp {

    static Scanner sc = new Scanner(System.in);
    static UserDAO userDAO = new UserDAO();
    static AssetDAO assetDAO = new AssetDAO();
    static LeaseDAO leaseDAO = new LeaseDAO();

    public static void main(String[] args) {
        System.out.println("=== Asset and Lease Management System ===");

        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Register (Customer)");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> login();
                case 2 -> registerCustomer();
                case 3 -> {
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void login() {
        System.out.print("Enter username: ");
        String uname = sc.next();
        System.out.print("Enter password: ");
        String pwd = sc.next();

        User user = userDAO.login(uname, pwd);

        if (user != null) {
            if (user.getRole().equalsIgnoreCase("ADMIN")) {
                while (true) {
                    System.out.println("\nWelcome Admin: " + user.getFullname());
                    System.out.println("1. Admin Menu");
                    System.out.println("2. Customer Menu");
                    System.out.println("3. Logout");
                    System.out.print("Choose option: ");
                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1 -> adminMenu();
                        case 2 -> customerMenu(user);
                        case 3 -> {
                            System.out.println("Logging out...");
                            return;
                        }
                        default -> System.out.println("Invalid choice!");
                    }
                }
            } else {
                customerMenu(user);
            }
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private static void registerCustomer() {
        System.out.print("Full Name: ");
        sc.nextLine(); // consume newline
        String fullname = sc.nextLine();
        System.out.print("Username: ");
        String username = sc.next();
        System.out.print("Password: ");
        String pwd = sc.next();
        System.out.print("Email: ");
        String email = sc.next();

        User user = new User();
        user.setFullname(fullname);
        user.setUsername(username);
        user.setPassword(pwd);
        user.setRole("CUSTOMER");
        user.setEmail(email);

        boolean success = userDAO.registerUser(user);
        if (success) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Registration failed.");
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n=== Admin Menu ===");
            System.out.println("1. Add Asset");
            System.out.println("2. View All Assets");
            System.out.println("3. Update Asset");
            System.out.println("4. Delete Asset");
            System.out.println("5. View All Leases");
            System.out.println("6. Update Lease Return Date");
            System.out.println("7. Delete Lease");
            System.out.println("8. Logout");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addAsset();
                case 2 -> assetDAO.getAllAssets().forEach(a ->
                    System.out.printf("%d - %s (%s) ₹%.2f [%s]\n",
                        a.getId(), a.getName(), a.getType(), a.getPrice(), a.getStatus()));
                case 3 -> updateAsset();
                case 4 -> deleteAsset();
                case 5 -> leaseDAO.getAllLeases().forEach(l ->
                    System.out.printf("LeaseID: %d | UserID: %d | AssetID: %d | From: %s | To: %s\n",
                        l.getId(), l.getUserId(), l.getAssetId(), l.getLeaseDate(), l.getReturnDate()));
                case 6 -> updateLease();
                case 7 -> deleteLease();
                case 8 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void customerMenu(User user) {
        while (true) {
            System.out.println("\n=== Customer Menu ===");
            System.out.println("1. View Available Assets");
            System.out.println("2. Lease an Asset");
            System.out.println("3. View My Leases");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> assetDAO.getAvailableAssets().forEach(a ->
                        System.out.printf("%d - %s (%s) ₹%.2f\n",
                                a.getId(), a.getName(), a.getType(), a.getPrice()));
                case 2 -> leaseAsset(user);
                case 3 -> leaseDAO.getLeasesByUser(user.getId()).forEach(l ->
                        System.out.printf("LeaseID: %d | AssetID: %d | From: %s | To: %s\n",
                                l.getId(), l.getAssetId(), l.getLeaseDate(), l.getReturnDate()));
                case 4 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    private static void deleteLease() {
        System.out.print("Enter Lease ID to delete: ");
        int leaseId = sc.nextInt();
        System.out.print("Enter Asset ID to mark as available: ");
        int assetId = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean success = leaseDAO.deleteLease(leaseId, assetId);
        if (success) {
            System.out.println("Lease deleted and asset marked as available.");
        } else {
            System.out.println("Failed to delete lease.");
        }
    }
    private static void addAsset() {
        System.out.print("Asset Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Asset Type: ");
        String type = sc.nextLine();

        System.out.print("Purchase Date (yyyy-mm-dd): ");
        String dateStr = sc.next();
        LocalDate purchaseDate = LocalDate.parse(dateStr);

        System.out.print("Cost: ");
        double cost = sc.nextDouble();
        sc.nextLine(); // consume newline

        Asset asset = new Asset();
        asset.setName(name);
        asset.setType(type);
        asset.setPurchaseDate(purchaseDate);
        asset.setPrice(cost);
        asset.setStatus("Available");

        boolean success = assetDAO.addAsset(asset);
        if (success) {
            System.out.println("Asset added successfully!");
        } else {
            System.out.println("Failed to add asset.");
        }
    }
    private static void updateAsset() {
        System.out.print("Enter Asset ID to update: ");
        int assetId = sc.nextInt();
        sc.nextLine();

        Asset asset = assetDAO.getAssetById(assetId);
        if (asset == null) {
            System.out.println("Asset not found.");
            return;
        }

        System.out.print("New Name (" + asset.getName() + "): ");
        String name = sc.nextLine();
        System.out.print("New Type (" + asset.getType() + "): ");
        String type = sc.nextLine();
        System.out.print("New Cost (" + asset.getPrice() + "): ");
        double cost = sc.nextDouble();
        sc.nextLine();
        System.out.print("New Status (" + asset.getStatus() + "): ");
        String status = sc.nextLine();

        asset.setName(name);
        asset.setType(type);
        asset.setPrice(cost);
        asset.setStatus(status);

        boolean success = assetDAO.updateAsset(asset);
        System.out.println(success ? "Asset updated successfully!" : "Update failed.");
    }
    
    private static void deleteAsset() {
        System.out.print("Enter Asset ID to delete: ");
        int assetId = sc.nextInt();
        sc.nextLine();

        boolean success = assetDAO.deleteAsset(assetId);
        System.out.println(success ? "Asset deleted successfully!" : "Deletion failed.");
    }

    private static void leaseAsset(User user) {
        System.out.print("Enter Asset ID to lease: ");
        int assetId = sc.nextInt();
        sc.nextLine(); // consume newline

        Asset asset = assetDAO.getAssetById(assetId);
        if (asset == null || !asset.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("Asset is not available for leasing.");
            return;
        }

        System.out.print("Enter lease duration (days): ");
        int days = sc.nextInt();
        sc.nextLine(); // consume newline

        Date today = new Date(System.currentTimeMillis());
        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DAY_OF_MONTH, days);
        Date returnDate = new Date(cal.getTimeInMillis());

        Lease lease = new Lease();
        lease.setUserId(user.getId());
        lease.setAssetId(assetId);
        lease.setLeaseDate(today);
        lease.setReturnDate(returnDate);

        leaseDAO.addLease(lease);
        assetDAO.updateAssetStatus(assetId, "Leased");
    }
    private static void updateLease() {
        System.out.print("Enter Lease ID to update: ");
        int leaseId = sc.nextInt();
        sc.nextLine();

        System.out.print("New Return Date (yyyy-mm-dd): ");
        String dateStr = sc.next();
        Date newReturnDate = Date.valueOf(dateStr);

        leaseDAO.updateReturnDate(leaseId, newReturnDate);
    }
}