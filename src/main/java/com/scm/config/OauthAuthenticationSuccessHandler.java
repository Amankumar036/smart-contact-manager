package com.scm.config;

import java.io.IOException;
import java.security.Key;
import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.ui.Model;

import com.scm.entities.Providers;
import com.scm.entities.user;
import com.scm.helpers.AppConstants;
import com.scm.repositories.userRepo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.val;

@Configuration
public class OauthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    Logger logger=LoggerFactory.getLogger(OauthAuthenticationSuccessHandler.class);

    @Autowired
    private userRepo repo;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {


       logger.info("OauthAuthenticationSuccessHandler");

      var oauth2AuthenticationToken=(OAuth2AuthenticationToken)authentication;

      String authorizedClientRegistrationId = oauth2AuthenticationToken.getAuthorizedClientRegistrationId();
       logger.info(authorizedClientRegistrationId);

      var oauthUser=(DefaultOAuth2User) authentication.getPrincipal();


       oauthUser.getAttributes().forEach((key, value) -> {
        logger.info(key + " : " + value);
    });

    user user=new user();
    user.setUser_id(UUID.randomUUID().toString());
    user.setRolesList(List.of(AppConstants.ROLE_USER));
    user.setEmailVerified(true);
    user.setEnable(true);


    if(authorizedClientRegistrationId.equalsIgnoreCase("google")){

      user.setEmail(oauthUser.getAttribute("email").toString());
      user.setProfilePic(oauthUser.getAttribute("picture").toString());
      user.setName(oauthUser.getAttribute("name").toString());
      user.setProviderId(oauthUser.getName());
      user.setProvider(Providers.GOOGLE);
     
    }
    else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){
     
      String email=oauthUser.getAttribute("email")!=null? oauthUser.getAttribute("email"):oauthUser
      .getAttribute("login").toString()+"@gamil.com";

      String picture=oauthUser.getAttribute("avatar_url").toString();
      String name = oauthUser.getAttribute("login").toString();
      String providerUserId =oauthUser.getName();

      user.setEmail(email);
      user.setProfilePic(picture);
      user.setName(name);
      user.setProviderId(providerUserId);
      user.setProvider(Providers.GITHUB);
      

    }else{
             logger.info("OauthAuthenticationSuccessHandler: Unknown Provider" );
    }

       user user2 = repo.findByEmail(user.getEmail()).orElse(null);
         if(user2==null){
            repo.save(user);
         }




















      //  DefaultOAuth2User user=(DefaultOAuth2User) authentication.getPrincipal();

      //  String email = user.getAttribute("email").toString();
      //  String name=user.getAttribute("name").toString();
      //  String picture=user.getAttribute("picture").toString();
      
      //  //create user and save in database

      //  user user2=new user();
      //  user2.setEmail(email);
      //  user2.setName(name);
      //  user2.setProfilePic(picture);
      //  user2.setPassword("password");
      //  user2.setUser_id(UUID.randomUUID().toString());
      //  user2.setProvider(Providers.GOOGLE);
      //  user2.setEnable(true);
      //  user2.setEmailVerified(true);
      //  user2.setProviderId(user.getName());
      //  user2.setAbout("User data saved by GOOGLE");
      //  user2.setRolesList(List.of(AppConstants.ROLE_USER));


      //  user user3 = repo.findByEmail(email).orElse(null);
      // if(user3==null){
      //   repo.save(user2);
      //   logger.info("user Saved:  " +email);
      // }


       new DefaultRedirectStrategy().sendRedirect(request, response, "/user/profile");
    }

    @Bean
    public ModelMapper modelMapper(){
      return new ModelMapper();
    }

}
