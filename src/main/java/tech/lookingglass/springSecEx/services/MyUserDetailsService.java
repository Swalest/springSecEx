package tech.lookingglass.springSecEx.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import tech.lookingglass.springSecEx.model.User;
import tech.lookingglass.springSecEx.model.UserPrincipal;
import tech.lookingglass.springSecEx.repository.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username){
        System.out.println("username: "+username);
        User user = repo.findByUsername(username);

        if(user == null){
            System.out.println("user Not Found !");
            throw new UsernameNotFoundException("user not found !");
        }

        return new UserPrincipal(user);
    }
}
