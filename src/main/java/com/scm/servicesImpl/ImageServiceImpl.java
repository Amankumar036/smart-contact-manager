package com.scm.servicesImpl;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.scm.services.ImageService;

@Service
public class ImageServiceImpl implements ImageService{

    @Autowired
    private Cloudinary cloudinary;

    // public ImageServiceImpl(Cloudinary cloudinary){
    //     this.cloudinary=cloudinary;
    // }

    @Override
    public String uploadImg(MultipartFile contactImg,String filename) {

        

       try {
        // byte[] data=new byte[contactImg.getInputStream().available()];
        // contactImg.getInputStream().read(data);
        // cloudinary.uploader().upload(data, ObjectUtils.asMap(
        //                      "public_id",filename));

        Map uploadResult = cloudinary.uploader().upload(
            contactImg.getBytes(),
            ObjectUtils.asMap("public_id", filename)
        );

            return this.getUrlFromPublicId(filename);                 
       } catch (IOException e) {
        
        e.printStackTrace();
        return null;
       }
        
    }

    @Override
    public String getUrlFromPublicId(String publicId) {
       
        return cloudinary
         .url()
         .transformation(
            new Transformation<>()
            .width(500)
            .height(500)
            .crop("fill")
            
         ).generate(publicId);
    }

}
