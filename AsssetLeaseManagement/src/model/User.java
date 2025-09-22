package model;

public class User {
    private int user_id;
    private String fullname;
    private String username;
    private String password;
    private String role;
    private String email;

    public int getId() { return user_id; }
    public void setId(int user_id) { this.user_id = user_id; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}