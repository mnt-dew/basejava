package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.*;

public class ListStorage extends AbstractStorage {
    private final List<Resume> storage = new ArrayList<>();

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
        List<Resume> sortedStorage = storage;
        sortedStorage.sort(STORAGE_COMPARATOR);
        return sortedStorage;
    }

    @Override
    public int size() {
        return storage.size();
    }

    @Override
    protected Object getSearchKey(String uuid) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getUuid().equals(uuid)) {
                return i;
            }
        }
        return null;
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Object key) {
        storage.set((Integer) key, resume);
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Object key) {
        storage.add(resume);
    }

    @Override
    protected Resume getResumeFromStorage(Object key) {
        return storage.get((Integer) key);
    }

    @Override
    protected void deleteResumeFromStorage(Object key) {
        int index = (Integer) key;
        storage.remove(index);
    }

    @Override
    protected boolean isExistKey(Object searchKey) {
        return searchKey != null;
    }
}
