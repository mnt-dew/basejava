package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.ArrayList;
import java.util.List;

public class ListStorage extends AbstractStorage {
    private final List<Resume> storage = new ArrayList<>();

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

    @Override
    protected List<Resume> getStorageList() {
        return new ArrayList<>(storage);
    }
}
