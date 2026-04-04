package repositories;

import models.User;

import java.sql.SQLException;

public interface UserRepository {
    User getByEmail(String username) throws SQLException;
}
