package repositories;

import configs.MysqlConn;
import configs.Repository;
import jakarta.inject.Inject;
import models.User;
import models.UserKind;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class UserRepositoryImp implements UserRepository{
    @Inject
    @MysqlConn
    private Connection conn;

    @Override
    public User getByEmail(String username) throws SQLException {
        User user=null;
        try(PreparedStatement stmt= conn.prepareStatement("SELECT * FROM taskweb.tbl_user u " +
                "LEFT JOIN taskweb.cat_user_kind cuk ON u.i_id_user_kind=cuk.i_id_user_kind " +
                "WHERE u.v_email=?")){
            stmt.setString(1,username);
            try (ResultSet rs= stmt.executeQuery()){
                if (rs.next()){
                    user=new User();
                    user.setEmail(rs.getString("v_email"));
                    user.setPassword(rs.getString("v_password"));
                    UserKind userKind=new UserKind();
                    userKind.setId_user_kind(rs.getInt("i_id_user_kind"));
                    user.setUser_kind(userKind);
                }
            }
        }
        return user;
    }
}
