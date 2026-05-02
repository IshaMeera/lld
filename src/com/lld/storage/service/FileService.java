package com.lld.storage.service;
import com.lld.storage.model.File;
import com.lld.storage.repository.FileRepository;
import com.lld.storage.repository.PermissionRepository;
import com.lld.storage.enums.FileStatus;
import com.lld.storage.enums.Role;

public class FileService {

    private FileRepository fileRepository;
    private StorageService storageService;
    private ValidateService validateService;
    private PermissionRepository permissionRepository;

    public FileService(FileRepository fileRepository, 
                       StorageService storageService,
                       ValidateService validateService, 
                       PermissionRepository permissionRepository
    ) {
        this.fileRepository = fileRepository;
        this.storageService = storageService;
        this.validateService = validateService;
        this.permissionRepository = permissionRepository;
    }

    public void uploadFile(File file, String userId, String folderId) {
        //validate
        validateService.validate(file);

        //store file
        String path = storageService.store(file);
        file.path = path;
        file.status = FileStatus.ACTIVE;
        //assign folder
        file.folderId = folderId;
        //save metadata
        fileRepository.save(file);
        //give uploader editor permission
        permissionRepository.addPermission(file.fileId, userId, Role.EDITOR);
    }

    public File getFile(String fileId, String userId) {
        File file = fileRepository.findById(fileId);
        if(file == null || file.status == FileStatus.TRASHED) {
            throw new RuntimeException("File not found");
        }

        Role role = permissionRepository.getRole(fileId, userId);
        if (role == null) {
            throw new RuntimeException("Access denied");
        }
        return fileRepository.findById(fileId);
    }

    public void deleteFile(String fileId, String userId) {
        Role role = permissionRepository.getRole(fileId, userId);
        if (role != Role.EDITOR) {
            throw new RuntimeException("Only editor can delete file");
        }
        File file = fileRepository.findById(fileId);
        file.status = FileStatus.TRASHED;
        fileRepository.save(file); //save - instead of deleting -> move to trash
    }

    public void restoreFile(String fileId, String userId){
        Role role = permissionRepository.getRole(fileId, userId);

        if(role != Role.EDITOR) {
            throw new RuntimeException("Only editor can restore file");
        }

        File file = fileRepository.findById(fileId);
        if(file == null || file.status != FileStatus.TRASHED) {
            throw new RuntimeException("File not found in trash");
        }

        file.status = FileStatus.ACTIVE;
        fileRepository.save(file);
    }

    public void shareFile(String fileId, String ownerId, String targetUserId, Role role){
        Role ownerRole = permissionRepository.getRole(fileId, ownerId);
        if(ownerRole != Role.EDITOR) {
            throw new RuntimeException("Only editor can share file");
        }
        if(role == null){
            throw new RuntimeException("Role must be specified");
        }
        permissionRepository.addPermission(fileId, targetUserId, role);
    }
}
