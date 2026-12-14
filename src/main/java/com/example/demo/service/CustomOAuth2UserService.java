package com.example.demo.service;


import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.example.demo.entity.AppUser;
import com.example.demo.repo.AppUserRepo;

@Service
public class CustomOAuth2UserService
        extends DefaultOAuth2UserService {

    @Autowired
    private AppUserRepo appUserRepository;

    @Override
    public OAuth2User loadUser(
            OAuth2UserRequest userRequest) {

        OAuth2User oauthUser =
                super.loadUser(userRequest);
        
        System.out.println(oauthUser.getAttributes());
        String githubUsername =
                oauthUser.getAttribute("login");

        System.out.println("Github Username = "
                + githubUsername);
        

        Set<GrantedAuthority> authorities =
                new HashSet<>();

        Optional<AppUser> optionalUser =
                appUserRepository.findByUsername(githubUsername);

        AppUser appUser = optionalUser.orElseThrow(
                () -> new RuntimeException(
                        "User not found"));

        authorities.add(
                new SimpleGrantedAuthority(
                        "ROLE_" + appUser.getRole()));

        return new DefaultOAuth2User(
                authorities,
                oauthUser.getAttributes(),
                "login");
    }
}
