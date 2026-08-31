package com.scm.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

    String uploadImg(MultipartFile contactImg,String fileName);

    String getUrlFromPublicId(String publicId);

}
