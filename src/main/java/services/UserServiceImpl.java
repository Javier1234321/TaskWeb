package services;

import configs.Service;
import jakarta.inject.Inject;
import models.User;
import repositories.UserRepository;
import java.sql.SQLException;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private UserRepository userRepository;

    @Inject
    public UserServiceImpl(UserRepository userRepository){this.userRepository=userRepository;}


    @Override
    public Optional<User> loggin(String gmail, String password) {
        try {
            return Optional.ofNullable(userRepository.getByEmail(gmail)).filter(u -> u.getPassword().equals(password));
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }
}
