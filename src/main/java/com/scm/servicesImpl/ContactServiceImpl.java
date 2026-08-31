package com.scm.servicesImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.scm.entities.Contact;
import com.scm.entities.user;
import com.scm.helper.ResourceNotFoundException;
import com.scm.repositories.ContactRepo;
import com.scm.services.ContactService;

@Service
public class ContactServiceImpl  implements ContactService{

    @Autowired
    private ContactRepo contactRepo;

    @Override
    public Contact save(Contact contact) {
       String ContactId=UUID.randomUUID().toString();
       contact.setId(ContactId);
       return contactRepo.save(contact);
    }

    @Override
    public Contact update(Contact contact) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public List<Contact> getAll() {
       return contactRepo.findAll();
    }

    @Override
    public Contact getById(String id) {
         return contactRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Contact Not Find By This id:"+id));
    }

    @Override
    public void delete(String id) {
            Contact find = contactRepo.findById(id).
            orElseThrow(()->new ResourceNotFoundException("Contact Not Find By This id:"+id));

            contactRepo.delete(find);
    }

    

    public List<Contact> getByUserId(String userId){
       return contactRepo.findByUserId(userId);
    }

    @Override
    public Page<Contact> getByUser(user user,int page,int size,String sortBy,String direction) {
          
       Sort sort= direction.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
       PageRequest pageble = PageRequest.of(page, size, sort);
       return contactRepo.findByUser(user, pageble);
    }

    @Override
    public Page<Contact> searchByName(String nameKeyword, int size, int page, String sortBy, String order) {
      Sort sort= order.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
       PageRequest pageble = PageRequest.of(page, size, sort);
       return contactRepo.findByNameContaining(nameKeyword, pageble);
    }

    @Override
    public Page<Contact> searchByEmail(String emailKeyword, int size, int page, String sortBy, String order) {
      Sort sort= order.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
       PageRequest pageble = PageRequest.of(page, size, sort);
       return contactRepo.findByEmailContaining(emailKeyword, pageble);
    }

    @Override
    public Page<Contact> searchByPhoneNumber(String phoneNumberKeyword, int size, int page, String sortBy,
         String order) {
     Sort sort= order.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
       PageRequest pageble = PageRequest.of(page, size, sort);
       return contactRepo.findByPhoneNumberContaining(phoneNumberKeyword, pageble);
    }

    
  
}
