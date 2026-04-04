package models;

public class UserKind {
    private int id_user_kind;
    private String user_kind;
    private String user_description;

    public UserKind() {
    }

    public int getId_user_kind() {
        return id_user_kind;
    }

    public void setId_user_kind(int id_user_kind) {
        this.id_user_kind = id_user_kind;
    }

    public String getUser_kind() {
        return user_kind;
    }

    public void setUser_kind(String user_kind) {
        this.user_kind = user_kind;
    }

    public String getUser_description() {
        return user_description;
    }

    public void setUser_description(String user_description) {
        this.user_description = user_description;
    }

}
