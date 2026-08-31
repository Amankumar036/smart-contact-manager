package com.scm.helpers;



import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;

@Configuration
public class Helper {

    public static String getEmailofLoggedInUsser(Authentication authentication){
     
        //  AuthenticationPrincipal principal =(AuthenticationPrincipal)authentication.getPrincipal();
        // DefaultOAuth2User principal = (DefaultOAuth2User) authentication.getPrincipal();

        if(authentication instanceof OAuth2AuthenticationToken){
                  

            var oauth2AuthenticationToken=(OAuth2AuthenticationToken)authentication;
            String clientId = oauth2AuthenticationToken.getAuthorizedClientRegistrationId();
          var auth2User =(OAuth2User) authentication.getPrincipal(); 
           String username="";

            if(clientId.equalsIgnoreCase("google")){
                 System.out.println("Getting user from Google:");
                username= auth2User.getAttribute("email").toString();

            }
            else if(clientId.equalsIgnoreCase("github")){
                   System.out.println("Getting user from Github:");
                      username=auth2User.getAttribute("email")!=null? auth2User.getAttribute("email"):auth2User
                  .getAttribute("login").toString()+"@gamil.com";
            }
            return username;

        }
        else{
            System.out.println("Getting user from local global========>>>>");
          return authentication.getName();
        }
        
    }

}
