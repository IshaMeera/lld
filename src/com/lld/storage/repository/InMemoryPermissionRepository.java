package com.lld.storage.repository;
import com.lld.storage.enums.Role;
import java.util.HashMap;
import java.util.Map;

public class InMemoryPermissionRepository implements PermissionRepository {
    private Map<String, Role> permissions = new HashMap<>();

    //key = fileId_userId
    private String key(String fileId, String userId) {
        return fileId + "_" + userId;
    }

    @Override
    public void addPermission(String fileId, String userId, Role role) {
        permissions.put(key(fileId, userId), role);
    }

    @Override
    public Role getRole(String fileId, String userId) {
        return permissions.get(key(fileId, userId));
    }
}
