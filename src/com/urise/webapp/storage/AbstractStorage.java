package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.model.Resume;

public abstract class AbstractStorage implements Storage {
    @Override
    public void update(Resume resume) {
        Object searchKey = getExistingKey(resume.getUuid());
        updateResumeInStorage(resume, searchKey);
    }

    @Override
    public void save(Resume resume) {
        Object searchKey = getNotExistingKey(resume.getUuid());
        saveResumeInStorage(resume, searchKey);
    }

    @Override
    public Resume get(String uuid) {
        Object searchKey = getExistingKey(uuid);
        return getResumeFromStorage(searchKey);
    }

    @Override
    public void delete(String uuid) {
        Object searchKey = getExistingKey(uuid);
        deleteResumeFromStorage(searchKey);
    }

    protected Object getExistingKey(String uuid) {
        Object searchKey = getSearchKey(uuid);

        if (!isExistKey(searchKey)) {
            throw new NotExistStorageException(uuid);
        }

        return searchKey;
    }

    protected Object getNotExistingKey(String uuid) {
        Object searchKey = getSearchKey(uuid);

        if (isExistKey(searchKey)) {
            throw new ExistStorageException(uuid);
        }

        return searchKey;
    }

    protected abstract Object getSearchKey(String uuid);

    protected abstract boolean isExistKey(Object searchKey);

    protected abstract void updateResumeInStorage(Resume resume, Object key);

    protected abstract void saveResumeInStorage(Resume resume, Object key);

    protected abstract Resume getResumeFromStorage(Object key);

    protected abstract void deleteResumeFromStorage(Object key);
}
