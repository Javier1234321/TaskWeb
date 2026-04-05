package services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

@ApplicationScoped
public class LoginServiceImpl implements LoginService{

    @Override
    public Optional<String> getUsername(HttpServletRequest request) {
        HttpSession session=request.getSession();
        String gmail=(String) session.getAttribute("gmail");
        if (gmail!=null){
            return Optional.of(gmail);
        }
        return Optional.empty();
    }
}
