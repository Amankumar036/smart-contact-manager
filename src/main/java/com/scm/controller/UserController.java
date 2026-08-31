package com.scm.controller;

import java.util.logging.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.entities.user;
import com.scm.helpers.Helper;
import com.scm.servicesImpl.userServiceImpl;

@Controller
@RequestMapping("/user")
public class UserController {


    private org.slf4j.Logger logger=LoggerFactory.getLogger(UserController.class);
     
    @Autowired
    private   userServiceImpl  serviceImpl;

    @GetMapping("/dashboard")
    public String dashboard(){
          return "user/dashboard";
    }

    @GetMapping("/profile")
    public String profile(){
        
         return "user/profile";
    }

}
