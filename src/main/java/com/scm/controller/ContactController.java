package com.scm.controller;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.scm.entities.Contact;
import com.scm.entities.user;
import com.scm.formDto.ContactForm;
import com.scm.helpers.Helper;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.services.ImageService;
import com.scm.services.userService;
import com.scm.servicesImpl.ContactServiceImpl;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("user/contacts")
public class ContactController {

     @Autowired
     private ContactServiceImpl contactServiceImpl;
    
     @Autowired
     private userService userService;
      
     @Autowired
     private ModelMapper modelMapper;
     
     @Autowired
     private ImageService imageService;

      private org.slf4j.Logger logger=LoggerFactory.getLogger(UserController.class);

    @GetMapping("/add")
    public String contact(Model model){
        ContactForm contactForm = new ContactForm();
    //    contactForm.setName("Aman");
    //    contactForm.setFavorite(true);
    //    contactForm.setDescription("Ab thik chal rha h..");

        model.addAttribute("contactForm", contactForm);
        return "user/add_contact";
    }

 
    @PostMapping("/add")
    public String svaeContact(@Valid    @ModelAttribute ContactForm contactForm,
        BindingResult bindingResult, Authentication authentication,HttpSession httpSession){
         

        //validation

        if(bindingResult.hasErrors()){ //agar koi error h to add_contact.html form me dikhega
            httpSession.setAttribute("message", Message.builder()
                 .content("Please correct the following errors")
                .type(MessageType.red)
                 .build());   
            return "user/add_contact";
        }
 
          String username= Helper.getEmailofLoggedInUsser(authentication);
           user user = userService.getUserByEmail(username);

           //logger.info("file information:{}",contactForm.getContactImg().getOriginalFilename());
    
           String fileName=UUID.randomUUID().toString();
           
            String uploadImg = imageService.uploadImg(contactForm.getContactImg(),fileName);




        // Contact contact = new Contact();
        // contact.setName(contactForm.getName());
        // contact.setEmail(contactForm.getEmail());
        // contact.setAddress(contactForm.getAddress());
        // contact.setDescription(contactForm.getDescription());
        // contact.setFavorite(contactForm.isFavorite());
        // contact.setUser(user);
        // contact.setLinkledInLink(contactForm.getLinkledInLink());
        // contact.setWebsiteLink(contactForm.getWebsiteLink());

        Contact contact = modelMapper.map(contactForm, Contact.class);
        contact.setUser(user);
        contact.setPicture(uploadImg);
        contact.setCloudinaryImgPublicId(fileName);
        contactServiceImpl.save(contact);

        httpSession.setAttribute("message", Message.builder()
                 .content("You have successfully added a new user")
                .type(MessageType.green)
                 .build());   
        
        System.out.println(contactForm);
        return "redirect:/user/contacts/add"; 
    }

    @RequestMapping
    public String viewContact(
        @RequestParam(value = "page" ,defaultValue = "0") int page,
        @RequestParam(value = "size",defaultValue = "10") int size,
        @RequestParam(value = "sortBy",defaultValue = "name") String sortBy,
        @RequestParam(value = "direction",defaultValue = "asc") String direction,
        Model model, Authentication authentication){

        String username=Helper.getEmailofLoggedInUsser(authentication);
      user user = userService.getUserByEmail(username);
      Page<Contact> pageContacts = contactServiceImpl.getByUser(user, page, size, sortBy, direction);
       model.addAttribute("contacts", pageContacts);
      return "user/contacts";
    }
    
    @RequestMapping("/search")
    public String search(
        @RequestParam("field") String field,
        @RequestParam("keyword") String value,
        @RequestParam(value = "size",defaultValue = "10") int size,
         @RequestParam(value = "page" ,defaultValue = "0") int page,
        @RequestParam(value = "sortBy",defaultValue = "name") String sortBy,
        @RequestParam(value = "direction",defaultValue = "asc") String direction,
        Model model
    ){
     
        logger.info("Field: " + field + ", Keyword: " + value);


         Page<Contact> pageSearch=null;
        if(field.equalsIgnoreCase("name")){
           pageSearch = contactServiceImpl.searchByName(value, size, page, sortBy, direction);
        }
        else if(field.equalsIgnoreCase("email")){
           pageSearch = contactServiceImpl.searchByEmail(value, size, page, sortBy, direction);
        }else if(field.equalsIgnoreCase("phone")){

        }

        logger.info("pageSearch{}",pageSearch);
       model.addAttribute("contacts", pageSearch);
        
        
        return "user/search";

    }

}
