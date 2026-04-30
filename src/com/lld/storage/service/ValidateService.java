package com.lld.storage.service;
import com.lld.storage.model.File;

public class ValidateService {
    public void validate(File file){
        if(file == null){
            throw new RuntimeException("File cannot be null");
        }
        if(file.name == null || file.name.trim().isEmpty()){
            throw new RuntimeException("File name is required");
        }
        if(file.size <= 0){
            throw new RuntimeException("Invalid file size");
        }
    }
}
