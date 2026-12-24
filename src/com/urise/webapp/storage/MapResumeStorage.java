package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapResumeStorage extends AbstractStorage<Resume> {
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
    protected Resume findSearchKey(String uuid) {
        return storage.get(uuid);
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Resume key) {
        storage.put(resume.getUuid(), resume);
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Resume key) {
        storage.put(resume.getUuid(), resume);
    }

    @Override
    protected Resume getResumeFromStorage(Resume key) {
        return key;
    }

    @Override
    protected void deleteResumeFromStorage(Resume key) {
        storage.remove((key).getUuid());
    }

    @Override
    protected boolean isExistKey(Resume searchKey) {
        return searchKey != null;
    }

    @Override
    protected List<Resume> getStorageList() {
        return Arrays.asList(storage.values().toArray(new Resume[0]));
    }
}
