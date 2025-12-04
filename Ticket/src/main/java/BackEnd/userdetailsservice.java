package BackEnd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class userdetailsservice implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return repository.findAll()
                         .stream()
                         .filter(u -> u.getEmail().equals(email))
                         .findFirst()
                         .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
