package com.lld.storage.repository;
import com.lld.storage.model.File;
import java.util.List;

public interface FileRepository {
    void save(File file);
    File findById(String fileId);
    void delete(String fileId);
    List<File> findByFolderId(String folderId);
}
