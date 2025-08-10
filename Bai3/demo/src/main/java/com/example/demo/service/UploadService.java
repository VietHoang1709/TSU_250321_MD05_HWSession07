package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadService {
    private final static String UPLOAD_PATH = "/Users/leviethoang/Desktop/uploadfile/";
    public String uploadFile(MultipartFile file) {
        return file.getOriginalFilename();
    }
}
