package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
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
    public Resume[] getAll() {
        return storage.toArray(new Resume[0]);
    }

    @Override
    public int size() {
        return storage.size();
    }

    @Override
    protected Object getKey(String uuid) {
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
    protected boolean keyExistInStorage(Object key, String uuid) {
        return key != null;
    }
}
