package com.scm.controller;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.entities.user;
import com.scm.helpers.Helper;
import com.scm.servicesImpl.userServiceImpl;

@ControllerAdvice
public class RootController {

    @Autowired
    private userServiceImpl serviceImpl;

    private org.slf4j.Logger logger=LoggerFactory.getLogger(RootController.class);
      
    @ModelAttribute
    public void addLoggedinUserInformation(Model model,Authentication authentication){
         if(authentication==null){
            return;
         }
        String username = Helper.getEmailofLoggedInUsser(authentication);
        logger.info("username: "+username);

        user userByEmail = serviceImpl.getUserByEmail(username);
        System.out.println(userByEmail.getName());
        System.out.println(userByEmail.getEmail());
        model.addAttribute("loggedInUser", userByEmail);
    }
}
