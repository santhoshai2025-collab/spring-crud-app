package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.AppUser;
import com.example.demo.repo.AppUserRepo;

// Note: no need to any of this method in controller since spring security will take of that automatically
// when request hit, it first validate the username from this class, then only go to controller once the authenticate is success
@Service
public class CustomUserDetailsService  implements UserDetailsService {

    @Autowired
    private AppUserRepo appUserRepo;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        AppUser appUser = appUserRepo.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return User.builder()
                .username(appUser.getUsername())
                .password("{noop}" + appUser.getPassword())
//                .password(appUser.getPassword())   -> this will throw error since spring expect password should be encoded, thats why we use noop -> noop will compare the pwd as it is with db
                .roles(appUser.getRole())
                .build();
    }
}

