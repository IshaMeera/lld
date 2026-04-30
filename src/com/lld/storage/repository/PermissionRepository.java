package com.lld.storage.repository;
import com.lld.storage.enums.Role;

public interface PermissionRepository {
    Role getRole(String fileId, String userId);

    void addPermission(String fileId, String userId, Role role);
}
