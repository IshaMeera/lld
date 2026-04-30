package com.lld.storage.service;
import com.lld.storage.model.File;

public class StorageService {
    public String store(File file) {
        //stimulate storing file and return path
        return "/uploads/" + file.name;
    }
}
