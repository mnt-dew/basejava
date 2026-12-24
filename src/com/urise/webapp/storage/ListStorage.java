package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.ArrayList;
import java.util.List;

public class ListStorage extends AbstractStorage<Integer> {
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
    protected Integer findSearchKey(String uuid) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getUuid().equals(uuid)) {
                return i;
            }
        }
        return null;
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Integer key) {
        storage.set(key, resume);
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Integer key) {
        storage.add(resume);
    }

    @Override
    protected Resume getResumeFromStorage(Integer key) {
        return storage.get(key);
    }

    @Override
    protected void deleteResumeFromStorage(Integer key) {
        storage.remove(key.intValue());
    }

    @Override
    protected boolean isExistKey(Integer searchKey) {
        return searchKey != null;
    }

    @Override
    protected List<Resume> getStorageList() {
        return new ArrayList<>(storage);
    }
}
