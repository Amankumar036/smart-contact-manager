package com.scm.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.entities.user;
import com.scm.formDto.userForm;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.servicesImpl.userServiceImpl;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;



@Controller
public class myController {

    @Autowired
    private userServiceImpl userServiceImpl;

   


    @GetMapping("/")
    public String home(){
        return "/home";
    }

     @RequestMapping("/home")
    public String home(Model model){
        System.out.println("home page ........................");
        model.addAttribute("name", "Aman Sharma");
        return "home";
    }

    @RequestMapping("/about")
    public String about(){
        return "about";
    }

     @RequestMapping("/service")
    public String service(){
        return "service";
    }

     @RequestMapping("/contact")
    public String contact(){
        return "contact";
    }

    @RequestMapping("/login")
    public String login(){
        return "login";
    }

    @RequestMapping("/register")
    public String signup(Model model){
       userForm userForm= new userForm();
       model.addAttribute("userForm", userForm);
        return "register";
    }
    
    @PostMapping("/do-register")
    public String doRegister(@Valid  @ModelAttribute userForm userform,BindingResult bindingResult,  HttpSession httpSession){

        System.out.println("printing...................................");
        
        // validation
        if(bindingResult.hasErrors()){
            return "register";
        }

        // user us=user.builder()
        // .name(userform.getName())
        // .email(userform.getEmail())
        // .password(userform.getPassword())
        // .about(userform.getAbout())
       
        // .profilePic("https://www.freepik.com/free-vector/user-circles-set_145856997.htm#fromView=keyword&page=1&position=0&uuid=8e9cdf55-808a-4742-b508-5f3fb575c893&query=Default+user")
        // .build();

        user user = new user();
        user.setName(userform.getName());
        user.setEmail(userform.getEmail());
        user.setPassword(userform.getPassword());
        user.setAbout(userform.getAbout());
        user.setPhoneNumber(userform.getContact());
        user.setProfilePic("https://www.freepik.com/free-vector/user-circles-set_145856997.htm#fromView=keyword&page=1&position=0&uuid=8e9cdf55-808a-4742-b508-5f3fb575c893&query=Default+user");

         userServiceImpl.saveUser(user);
        System.out.println("Data save");

         Message message = Message.builder().content("Registration Successful").type(MessageType.green).build();
        httpSession.setAttribute("message",message );

        return "redirect:/register";
    }
}
