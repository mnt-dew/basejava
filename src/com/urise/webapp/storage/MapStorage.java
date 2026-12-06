package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.*;

public class MapStorage extends AbstractStorage {
    private final Map<String, Resume> storage = new HashMap<>();

    private static final Comparator<Resume> STORAGE_COMPARATOR = (o1, o2) -> {
        if (Objects.equals(o1.getFullName(), o2.getFullName())) {
            return o1.getUuid().compareTo(o2.getUuid());
        }
        return o1.getFullName().compareTo(o2.getFullName());
    };

    @Override
    public void clear() {
        storage.clear();
    }

    @Override
    public List<Resume> getAllSorted() {
        List<Resume> storageList = Arrays.asList(storage.values().toArray(new Resume[0]));
        storageList.sort(STORAGE_COMPARATOR);
        return storageList;
    }

    @Override
    public int size() {
        return storage.size();
    }

    @Override
    protected Object getSearchKey(String uuid) {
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
}
