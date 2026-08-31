package com.scm.validators;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FileValidator implements ConstraintValidator<ValidFile,MultipartFile> {

   private static final long Max_file_Size=1024 * 1024 * 2;


    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
       

     if(file==null || file.isEmpty()){
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate("File cann't be empty").addConstraintViolation();
        return false;
     }


     if(file.getSize()>Max_file_Size){
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate("File size should be under 2MB").addConstraintViolation();
        return false;   
     }

   return true;
    }

    

}
