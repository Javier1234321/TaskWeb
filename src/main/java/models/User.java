package models;

public class User {
    private int id;
    private String password;
    private String email;
    private UserKind user_kind;


    public User() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserKind getUser_kind() {
        return user_kind;
    }

    public void setUser_kind(UserKind user_kind) {
        this.user_kind = user_kind;
    }
}
