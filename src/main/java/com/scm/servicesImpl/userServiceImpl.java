package com.scm.servicesImpl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;

import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.scm.entities.user;
import com.scm.helper.ResourceNotFoundException;
import com.scm.helpers.AppConstants;
import com.scm.repositories.userRepo;
import com.scm.services.userService;

@Service
public class userServiceImpl implements userService{

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private userRepo userRepo;


    @Override
    public user saveUser(user user) {
        String uuidString = UUID.randomUUID().toString();
        user.setUser_id(uuidString);
        
      user.setPassword(passwordEncoder.encode(user.getPassword()));
      user.setRolesList(List.of(AppConstants.ROLE_USER));
       
      return userRepo.save(user);
    }

    @Override
    public Optional<user> getUserById(String id) {
       
        return userRepo.findById(id);
    }

    @Override
    public Optional<user> updateUser(user user) {
      user user2= userRepo.findById(user.getUser_id())
      .orElseThrow(()->new ResourceNotFoundException("user not found"));

      user2.setName(user.getName());
      user2.setEmail(user.getEmail());
      user2.setPassword(user.getPassword());
      user2.setAbout(user.getAbout());
      user2.setPhoneNumber(user.getPhoneNumber());
      user2.setProfilePic(user.getProfilePic());
      user2.setEnable(user.isEnable());
      user2.setEmailVerified(user.isEmailVerified());
      user2.setPhoneVerified(user.isPhoneVerified());
      user2.setProvider(user.getProvider());
      user2.setProviderId(user.getProviderId());

      user saveUser=userRepo.save(user2);
      return Optional.ofNullable(saveUser);


    }

    @Override
    public void deleteUser(String id) {
       
        user user2= userRepo.findById(id)
      .orElseThrow(()->new ResourceNotFoundException("user not found"));
        
      userRepo.delete(user2);
    }

    @Override
    public boolean isUserExist(String userId) {
        user user2= userRepo.findById(userId)
        .orElse(null);

        return user2!= null ? true:false;
    }

    @Override
    public boolean isUserExistByEmail(String email) {
       
       user user2= userRepo.findByEmail(email).orElse(null);
        return user2!= null ? true:false;
    }

    @Override
    public List<user> getAllUser() {
        return userRepo.findAll();
    }

    @Override
    public user getUserByEmail(String email) {
       
        return userRepo.findByEmail(email).orElse(null);
    }

}
