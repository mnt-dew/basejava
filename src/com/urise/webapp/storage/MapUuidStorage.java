package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapUuidStorage extends AbstractStorage {
    private final Map<String, Resume> storage = new HashMap<>();

    @Override
    public void clear() {
        storage.clear();
    }

    @Override
    public int size() {
        return storage.size();
    }

    @Override
    protected Object findSearchKey(String uuid) {
        if (storage.containsKey(uuid)) {
            return uuid;
        }
        return null;
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Object key) {
        storage.put((String) key, resume);
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Object key) {
        storage.put(resume.getUuid(), resume);
    }

    @Override
    protected Resume getResumeFromStorage(Object key) {
        return storage.get(key);
    }

    @Override
    protected void deleteResumeFromStorage(Object key) {
        storage.remove((String) key);
    }

    @Override
    protected boolean isExistKey(Object searchKey) {
        return searchKey != null;
    }

    @Override
    protected List<Resume> getStorageList() {
        return Arrays.asList(storage.values().toArray(new Resume[0]));
    }
}
