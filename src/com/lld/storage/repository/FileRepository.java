package com.lld.storage.repository;
import com.lld.storage.model.File;

public interface FileRepository {
    void save(File file);
    File findById(String fileId);
    void delete(String fileId);
}
