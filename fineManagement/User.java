package fineManagement;
public class User {
    public int userId;
    public String name;
    public String email;
    public String password;
    public String role;
    public User(int userId,String name,String email,String password,String role){
        this.userId=userId;
        this.name=name;
        this.email=email;
        this.password=password;
        this.role=role;
    }
    public boolean login(String email,String password) {
        return this.email.equals(email) && this.password.equals(password);
    }
    public int getUserId() {
        return userId;
    }
    public String getRole() {
        return role;
    }
    public void viewProfile() {
        System.out.println("ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Role: " + role);
    }
}