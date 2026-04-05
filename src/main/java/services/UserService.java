package services;

import models.User;

import java.util.Optional;

public interface UserService {
    Optional<User> loggin(String gmail,String password);
}
