package ru.itis.medportal.security.userdetails;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import ru.itis.medportal.model.User;
import ru.itis.medportal.repository.UserRepository;

@Component
public class BaseUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    public BaseUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        return new BaseUserDetails(user);
    }
}
