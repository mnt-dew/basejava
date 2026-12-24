package com.urise.webapp.storage;

import com.urise.webapp.exception.StorageException;
import com.urise.webapp.model.Resume;

import java.util.Arrays;
import java.util.List;

public abstract class AbstractArrayStorage extends AbstractStorage<Integer> {
    public static final int STORAGE_LIMIT = 10000;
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
        size++;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    protected boolean isExistKey(Integer searchKey) {
        return searchKey >= 0;
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Integer searchKey) {
        int index = (Integer) searchKey;
        storage[index] = resume;
    }

    @Override
    protected Resume getResumeFromStorage(Integer searchKey) {
        int index = (Integer) searchKey;
        return storage[index];
    }

    @Override
    protected void deleteResumeFromStorage(Integer searchKey) {
        deleteResumeByKey(searchKey);
        storage[size - 1] = null;
        size--;
    }

    abstract protected void deleteResumeByKey(Integer key);

    @Override
    protected List<Resume> getStorageList() {
        return Arrays.asList(Arrays.copyOf(storage, size));
    }
}
