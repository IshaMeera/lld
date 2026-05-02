package com.lld.storage.model;
import java.time.LocalDateTime;
import com.lld.storage.enums.FileStatus;

public class File {
    public String fileId;
    public String name;
    public long size;
    public String type;
    public String path;
    public String ownerId;
    public String folderId;
    public FileStatus status;
    public LocalDateTime createdAt;
    public LocalDateTime modifiedAt;
}
