package com.lld.storage.repository;
import com.lld.storage.model.File;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class InMemoryFileRepository implements FileRepository {
    private Map<String, File> storage = new HashMap<>();

    @Override
    public void save(File file) {
        storage.put(file.fileId, file);
    }
    @Override
    public File findById(String fileId) {
        return storage.get(fileId);
    }
    @Override
    public void delete(String fileId) {
        storage.remove(fileId);
    }
    @Override
    public List<File> findByFolderId(String folderId) {
        List<File> result = new ArrayList<>();

        for(File file : storage.values()){
            if(folderId == null && file.folderId == null){
                result.add(file);            
            } else if(folderId != null && folderId.equals(file.folderId)){
                result.add(file);  
            }
        }
        return result;
    }
}
