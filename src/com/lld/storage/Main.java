package com.lld.storage;
import com.lld.storage.model.File;
import com.lld.storage.repository.FileRepository;
import com.lld.storage.service.FileService;
import com.lld.storage.service.StorageService;
import com.lld.storage.repository.InMemoryFileRepository;
import com.lld.storage.repository.PermissionRepository;
import com.lld.storage.repository.InMemoryPermissionRepository;
import com.lld.storage.service.ValidateService;

import java.util.List;

import com.lld.storage.enums.Role;
import com.lld.storage.model.Folder;
import com.lld.storage.repository.FolderRepository;
import com.lld.storage.repository.InMemoryFolderRepository;
import com.lld.storage.service.FolderService;

public class Main{
    public static void main(String[] args) {
    
    StorageService storage = new StorageService();
    FileRepository fileRepo = new InMemoryFileRepository();
    PermissionRepository permissionRepo = new InMemoryPermissionRepository();
    ValidateService validateService = new ValidateService();
    FileService fileService = new FileService(fileRepo, storage, validateService, permissionRepo);
    FolderRepository folderRepo = new InMemoryFolderRepository();
    FolderService folderService = new FolderService(folderRepo, fileRepo);

    String owner = "user1";
    String userId2 = "user2";

    //create folders
    Folder root = new Folder();
    root.folderId = "f1";
    root.name = "Documents";
    root.parentFolderId = null;
    root.ownerId = owner;

    folderService.createFolder(root, owner);
    System.out.println("Root folder created");

    Folder subFolder = new Folder();
    subFolder.folderId = "f2";
    subFolder.name = "Work";
    subFolder.parentFolderId = "f1";
    subFolder.ownerId = owner;

    folderService.createFolder(subFolder, owner);
    System.out.println("Sub folder created");

    //upload file
    File file = new File();
    file.fileId = "file1";
    file.name = "report.pdf";
    file.type = "pdf";
    file.size = 1024 * 1024 * 1024; //1GB

    File file2 = new File();
    file2.fileId = "file2";
    file2.name = "presentation.pptx";
    file2.type = "pptx";
    file2.size = 500 * 1024 * 1024; //500MB

    fileService.uploadFile(file, owner, "f2");
    fileService.uploadFile(file2, owner, "f2");
    System.out.println("File uploaded into subfolder");

    //fetch files in folder
    List<File> filesInFolder = fileRepo.findByFolderId("f2");
    for (File f : filesInFolder) {
            System.out.println("File in folder f2: " + f.name);
        }
    
    //share file
    fileService.shareFile("file1", owner, userId2, Role.VIEWER);
    System.out.println("File shared");

    File sharedFile = fileService.getFile("file1", userId2);
    System.out.println("Shared file accessed by user2: " + sharedFile.name);

    //move folder
    Folder newParent = new Folder();
    newParent.folderId = "f3";
    newParent.name = "Archives";
    newParent.parentFolderId = null;
    newParent.ownerId = owner;

    folderService.createFolder(newParent, owner);
    folderService.moveFolder("f2", "f3", owner);
    System.out.println("Folder folder f2 moved under f3");

    //fetch files in new folder
    List<File> filesInNewFolder = fileRepo.findByFolderId("f3");
    for (File f : filesInNewFolder) {
            System.out.println("File in folder f3: " + f.name);
        }

    //get files in folder f3
    List<File> files = fileRepo.findByFolderId("f2");
    for (File f : files) {
        System.out.println("File in folder f2: " + f.name); //Folders move, files follow logically — not physically
    }

    //delete folder
    folderService.deleteFolder("f3", owner);
    System.out.println("Folder f3 deleted along with subfolder and file(recursive delete)");

    //verify delete
    try {
        fileService.getFile("file1", owner);
    } catch (RuntimeException e) {
        System.out.println("File not found after folder deletion, as expected");
    }
}
}