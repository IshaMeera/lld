package com.lld.storage.service;
import com.lld.storage.model.Folder;
import com.lld.storage.repository.FolderRepository;
import java.util.List;
import com.lld.storage.model.File;
import com.lld.storage.repository.FileRepository;

public class FolderService {
    private FolderRepository folderRepository;
    private FileRepository fileRepository;
    
    public FolderService(FolderRepository folderRepository, FileRepository fileRepository){
        this.folderRepository = folderRepository;
        this.fileRepository = fileRepository;
    }

    public void createFolder(Folder folder, String userId){
        if(folder == null || folder.name == null){
            throw new IllegalArgumentException("Folder and folder name cannot be null");
        }

        if(folder.parentFolderId != null){
            Folder parent = folderRepository.findById(folder.parentFolderId);
            if(parent == null){
                throw new IllegalArgumentException("Parent folder does not exist");
            }
            if(!parent.ownerId.equals(userId)){
                throw new IllegalArgumentException("User does not have permission to create folder under the specified parent");
            }
        }
        folder.ownerId = userId;
        folderRepository.save(folder);
    }

    public List<Folder> getSubFolders(String parentId){
        return folderRepository.findByParentId(parentId);
    }

    public void deleteFolder(String folderId, String userId){
        Folder folder = folderRepository.findById(folderId);
        if(folder == null){
            throw new RuntimeException("Folder not found");
        }
        if(!folder.ownerId.equals(userId)){
            throw new RuntimeException("User does not have permission to delete this folder");
        }
        deleteSubFolders(folderId, userId);

        List<File> files = fileRepository.findByFolderId(folderId);
        for(File file : files){
            fileRepository.delete(file.fileId);
        }
        folderRepository.delete(folderId);
    }

    public void moveFolder(String folderId, String newParentId, String userId){
        Folder folder = folderRepository.findById(folderId);

        if(folder == null){
            throw new RuntimeException("Folder not found");
        }

        if(!folder.ownerId.equals(userId)){
            throw new RuntimeException("User does not have permission to move this folder");
        }

        if(newParentId != null){
            Folder newParent = folderRepository.findById(newParentId);
            if(newParent == null){
                throw new RuntimeException("Target folder not found");
            }
        }
        if(isSubFolder(folderId, newParentId)){
            throw new RuntimeException("Cannot move folder inside itself");
        }
        folder.parentFolderId = newParentId;
        folderRepository.save(folder);
    }

    private void deleteSubFolders(String parentId, String userId){
        List<Folder> subFolders = folderRepository.findByParentId(parentId);
        for(Folder sub : subFolders){
            deleteFolder(sub.folderId, userId);
        }
    }

    private boolean isSubFolder(String folderId, String targetId){
        if(targetId == null) return false;

        if(targetId.equals(folderId)) return true;

        Folder target = folderRepository.findById(targetId);
        while(target != null){
            if(target.parentFolderId == null) return false;
            if(target.parentFolderId.equals(folderId)) return true;
            target = folderRepository.findById(target.parentFolderId);
        }
        return false;
    }
}