package com.lld.storage.model;
import java.time.LocalDateTime;
import com.lld.storage.enums.FileStatus;

public class File {
    public String fileId;
    public String name;
    public long size;
    String type;
    public String path;
    String ownerId;
    public FileStatus status;
    LocalDateTime createdAt;
    LocalDateTime modifiedAt;
}
