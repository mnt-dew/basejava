package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.model.Resume;

public abstract class AbstractStorage implements Storage {
    @Override
    public void update(Resume resume) {
        Object key = getExistingKey(resume.getUuid());
        updateResumeInStorage(resume, key);
    }

    @Override
    public void save(Resume resume) {
        Object key = getNotExistingKey(resume.getUuid());
        saveResumeInStorage(resume, key);
    }

    @Override
    public Resume get(String uuid) {
        Object key = getExistingKey(uuid);
        return getResumeFromStorage(key);
    }

    @Override
    public void delete(String uuid) {
        Object key = getExistingKey(uuid);
        deleteResumeFromStorage(key);
    }

    protected Object getExistingKey(String uuid) {
        Object key = getSearchKey(uuid);

        if (!isKeyExist(key)) {
            throw new NotExistStorageException(uuid);
        }

        return key;
    }

    protected Object getNotExistingKey(String uuid) {
        Object key = getSearchKey(uuid);

        if (isKeyExist(key)) {
            throw new ExistStorageException(uuid);
        }

        return key;
    }

    protected abstract Object getSearchKey(String uuid);

    protected abstract boolean isKeyExist(Object key);

    protected abstract void updateResumeInStorage(Resume resume, Object key);

    protected abstract void saveResumeInStorage(Resume resume, Object key);

    protected abstract Resume getResumeFromStorage(Object key);

    protected abstract void deleteResumeFromStorage(Object key);
}
