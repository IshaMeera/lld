package com.lld.storage.repository;
import com.lld.storage.model.File;
import java.util.HashMap;
import java.util.Map;

public class InMemoryFileRepository implements FileRepository {
    private Map<String, File> storage = new HashMap<>();

    @Override
    public void save(File file) {
        storage.put(file.fileId, file);
    }
    @Override
    public File findById(String fileId) {
        return storage.get(fileId);
    }
    @Override
    public void delete(String fileId) {
        storage.remove(fileId);
    }
}
