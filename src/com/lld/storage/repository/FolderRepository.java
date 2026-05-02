package com.lld.storage.repository;
import com.lld.storage.model.Folder;
import java.util.List;

public interface FolderRepository {
    void save(Folder folder);

    Folder findById(String folderId);

    List<Folder> findByParentId(String parentId); //a parent folder can have multiple child folders

    void delete(String folderId);
}
