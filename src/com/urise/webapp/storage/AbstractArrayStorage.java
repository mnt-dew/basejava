package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.exception.StorageException;
import com.urise.webapp.model.Resume;

import java.util.Arrays;

public abstract class AbstractArrayStorage extends AbstractStorage {
    public static final int STORAGE_LIMIT = 100000;
    protected final Resume[] storage = new Resume[STORAGE_LIMIT];
    protected int size = 0;

    @Override
    public void clear() {
        Arrays.fill(storage, 0, size, null);
        size = 0;
    }

    @Override
    public void save(Resume resume) {
        if (size == STORAGE_LIMIT) {
            throw new StorageException("Хранилище переполнено!", resume.getUuid());
        }
        super.save(resume);
    }

    @Override
    public Resume[] getAll() {
        return Arrays.copyOf(storage, size);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Object key) {
        int index = (Integer) key;
        storage[index] = resume;
    }

    @Override
    protected Resume getResumeFromStorage(Object key) {
        int index = (Integer) key;
        return storage[index];
    }

    @Override
    protected boolean keyExistInStorage(Object key, String uuid) {
        return (Integer) key >= 0;
    }
}
