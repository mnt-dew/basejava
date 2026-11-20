package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.model.Resume;

public abstract class AbstractStorage implements Storage {
    @Override
    public void update(Resume resume) {
        String uuid = resume.getUuid();
        Object key = getKey(uuid);
        if (!keyExistInStorage(key, uuid)) {
            throw new NotExistStorageException(uuid);
        }
        updateResumeInStorage(resume, key);
    }

    @Override
    public void save(Resume resume) {
        String uuid = resume.getUuid();

        Object key = getKey(uuid);
        if (keyExistInStorage(key, uuid)) {
            throw new ExistStorageException(uuid);
        }

        saveResumeInStorage(resume, key);
    }

    @Override
    public Resume get(String uuid) {
        Object key = getKey(uuid);
        if (!keyExistInStorage(key, uuid)) {
            throw new NotExistStorageException(uuid);
        }
        return getResumeFromStorage(key);
    }

    @Override
    public void delete(String uuid) {
        Object key = getKey(uuid);

        if (!keyExistInStorage(key, uuid)) {
            throw new NotExistStorageException(uuid);
        }

        deleteResumeFromStorage(key);
    }

    protected abstract boolean keyExistInStorage(Object key, String uuid);

    protected abstract Object getKey(String uuid);

    protected abstract void updateResumeInStorage(Resume resume, Object key);

    protected abstract void saveResumeInStorage(Resume resume, Object key);

    protected abstract Resume getResumeFromStorage(Object key);

    protected abstract void deleteResumeFromStorage(Object key);
}
