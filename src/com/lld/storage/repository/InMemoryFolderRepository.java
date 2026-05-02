package com.lld.storage.repository;
import com.lld.storage.model.Folder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class InMemoryFolderRepository implements FolderRepository {
    private Map<String, Folder> storage = new HashMap<>();

    @Override
    public void save(Folder folder) {
        storage.put(folder.folderId, folder);
    }

    @Override
    public Folder findById(String folderId) {
        return storage.get(folderId);
    }

    @Override
    public List<Folder> findByParentId(String parentId){
        List<Folder> result = new ArrayList<>();

        for(Folder folder : storage.values()){
            if(parentId == null && folder.parentFolderId == null){
                result.add(folder);
            } else if(parentId != null && parentId.equals(folder.parentFolderId)){
                result.add(folder);
            }
        }
        return result;
    }

    @Override
    public void delete(String folderId) {
        storage.remove(folderId);
    }   
}
