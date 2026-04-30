package com.lld.storage;
import com.lld.storage.model.File;
import com.lld.storage.repository.FileRepository;
import com.lld.storage.service.FileService;
import com.lld.storage.service.StorageService;
import com.lld.storage.repository.InMemoryFileRepository;
import com.lld.storage.repository.PermissionRepository;
import com.lld.storage.repository.InMemoryPermissionRepository;
import com.lld.storage.service.ValidateService;

public class Main{
    public static void main(String[] args) {
    
    StorageService storage = new StorageService();
    FileRepository repo = new InMemoryFileRepository();
    PermissionRepository permissionRepo = new InMemoryPermissionRepository();
    ValidateService validateService = new ValidateService();
    FileService fileService = new FileService(repo, storage, validateService, permissionRepo);

    File file = new File();
    file.fileId = "1";
    file.name = "file1.txt";
    file.size = 100;
    String userId = "user1";

    fileService.uploadFile(file, userId);
    System.out.println("File uploaded with path: " + file.path);
    System.out.println("File uploaded successfully");

    File fetchedFile = fileService.getFile("1", userId);
    System.out.println("Fetched File: " + fetchedFile.name + ", Path: " + fetchedFile.path);

    fileService.deleteFile("1", userId);
    System.out.println("File moved to trash");

    fileService.restoreFile("1", userId);
    System.out.println("File restored successfully");

    File restoredFile = fileService.getFile("1", userId);
    System.out.println("Restored File: " + restoredFile.name + ", Status: " + restoredFile.status + ", Path: " + restoredFile.path);
}
}